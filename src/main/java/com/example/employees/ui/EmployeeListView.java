package com.example.employees.ui;

import com.example.employees.Employee;
import com.example.employees.EmployeeService;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.badge.Badge;
import com.vaadin.flow.component.badge.BadgeVariant;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.dependency.StyleSheet;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.masterdetaillayout.MasterDetailLayout;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.radiobutton.RadioButtonGroup;
import com.vaadin.flow.component.radiobutton.RadioGroupVariant;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.component.textfield.EmailField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

import java.time.LocalDate;
import java.time.Period;

@Route(value = "employees")
@PageTitle("Employees")
@StyleSheet("employees-view.css")
public class EmployeeListView extends VerticalLayout {

    private final EmployeeService employeeService;

    private final Grid<Employee> grid = new Grid<>();
    private final EmployeeForm form;
    private final MasterDetailLayout masterDetail = new MasterDetailLayout();

    public EmployeeListView(EmployeeService employeeService) {
        this.employeeService = employeeService;
        this.form = new EmployeeForm();

        setSizeFull();
        setPadding(false);
        setSpacing(false);

        add(createTabs(), createToolbar(), createBody());
        configureGrid();
        // Open the detail by default with Liam Johnson
        var liam = employeeService.findAll().stream()
                .filter(e -> e.getFullName().equals("Liam Johnson") && e.getJobTitle().equals("Logistics handler"))
                .findFirst().orElse(employeeService.findAll().get(0));
        grid.select(liam);
    }

    private Component createTabs() {
        var employeeListTab = new Tab("Employee List");
        var orgChartTab = new Tab("Organization Chart");
        var tabs = new Tabs(employeeListTab, orgChartTab);
        tabs.addClassName("employees-tabs");

        var header = new HorizontalLayout(tabs);
        header.setWidthFull();
        header.setPadding(false);
        header.addClassName("employees-header");
        return header;
    }

    private Component createToolbar() {
        var totalKpi = createKpi("Total employees", String.valueOf(employeeService.totalEmployees()),
                "+14 this year");
        var logisticsKpi = createKpi("Logistics employees", String.valueOf(employeeService.logisticsEmployees()),
                "78% of all");

        var kpis = new HorizontalLayout(totalKpi, createDivider(), logisticsKpi);
        kpis.setAlignItems(FlexComponent.Alignment.STRETCH);
        kpis.setSpacing("var(--vaadin-gap-l)");

        var exportBtn = new Button("Export", VaadinIcon.UPLOAD_ALT.create());
        var addBtn = new Button("Add employee", VaadinIcon.PLUS.create());
        addBtn.addThemeVariants(ButtonVariant.PRIMARY);

        var actions = new HorizontalLayout(exportBtn, addBtn);
        actions.setSpacing("var(--vaadin-gap-s)");

        var toolbar = new HorizontalLayout(kpis, actions);
        toolbar.setWidthFull();
        toolbar.setPadding(false);
        toolbar.setAlignItems(FlexComponent.Alignment.CENTER);
        toolbar.setJustifyContentMode(FlexComponent.JustifyContentMode.BETWEEN);
        toolbar.addClassName("employees-toolbar");
        return toolbar;
    }

    private Component createDivider() {
        var divider = new Div();
        divider.addClassName("kpi-divider");
        return divider;
    }

    private Component createKpi(String label, String value, String secondary) {
        var labelSpan = new Span(label);
        labelSpan.addClassName("kpi-label");
        var valueSpan = new Span(value);
        valueSpan.addClassName("kpi-value");
        var secondarySpan = new Span();
        if (secondary != null && secondary.startsWith("+")) {
            var plus = new Span(secondary.substring(0, secondary.indexOf(' ')));
            plus.addClassName("kpi-positive");
            var rest = new Span(secondary.substring(secondary.indexOf(' ')));
            rest.addClassName("kpi-secondary");
            secondarySpan.add(plus, rest);
        } else {
            secondarySpan.setText(secondary);
            secondarySpan.addClassName("kpi-secondary");
        }
        var kpi = new VerticalLayout(labelSpan, valueSpan, secondarySpan);
        kpi.setPadding(false);
        kpi.setSpacing(false);
        kpi.setWidth("200px");
        kpi.addClassName("kpi");
        return kpi;
    }

    private Component createBody() {
        masterDetail.setSizeFull();
        masterDetail.setMasterMinSize("450px");
        masterDetail.setDetailSize("584px");
        masterDetail.setMaster(grid);
        masterDetail.setDetail(form);
        return masterDetail;
    }

    private void configureGrid() {
        grid.setSelectionMode(Grid.SelectionMode.SINGLE);
        grid.addColumn(Employee::getFullName).setHeader("Name").setAutoWidth(true).setFlexGrow(1);
        grid.addColumn(Employee::getDepartment).setHeader("Department").setAutoWidth(true);
        grid.addColumn(Employee::getJobTitle).setHeader("Job title").setAutoWidth(true);
        grid.addComponentColumn(this::createStatusBadge).setHeader("Status").setWidth("130px").setFlexGrow(0);
        grid.addColumn(e -> e.getJoinedOn() == null ? "" : e.getJoinedOn().toString())
                .setHeader("Started").setAutoWidth(true);

        grid.setItems(employeeService.findAll());
        grid.setSizeFull();

        grid.asSingleSelect().addValueChangeListener(event -> {
            Employee selected = event.getValue();
            if (selected != null) {
                form.setEmployee(selected);
                masterDetail.setDetail(form);
            }
        });
    }

    private Badge createStatusBadge(Employee employee) {
        var badge = switch (employee.getStatus()) {
            case ACTIVE -> {
                var b = new Badge("Active");
                b.addThemeVariants(BadgeVariant.SUCCESS);
                yield b;
            }
            case INACTIVE -> {
                var b = new Badge("Inactive");
                b.addThemeVariants(BadgeVariant.ERROR);
                yield b;
            }
            case ON_LEAVE -> new Badge("On leave");
        };
        return badge;
    }

    private static class EmployeeForm extends VerticalLayout {

        private final H2 titleHeading = new H2();
        private final Span serviceLabel = new Span();
        private final Badge tasksBadge = new Badge("");
        private final TextField firstName = new TextField("First name");
        private final TextField lastName = new TextField("Last name");
        private final TextField phone = new TextField("Phone");
        private final EmailField email = new EmailField("Email");
        private final DatePicker dateOfBirth = new DatePicker("Date of Birth");
        private final ComboBox<String> department = new ComboBox<>("Department");
        private final ComboBox<String> jobTitle = new ComboBox<>("Job title");
        private final RadioButtonGroup<Employee.Status> status = new RadioButtonGroup<>();

        EmployeeForm() {
            addClassName("employee-form");
            setSizeFull();
            setPadding(false);
            setSpacing(false);

            department.setItems("Marketing", "Deliveries", "Finance", "HR", "Engineering");
            jobTitle.setItems("Content strategist", "Logistics handler", "Accountant",
                    "Recruiter", "Marketing lead", "CFO", "CTO");
            tasksBadge.addThemeVariants(BadgeVariant.SUCCESS);
            tasksBadge.addClassName("assigned-tasks-badge");

            var i18n = new com.vaadin.flow.component.datepicker.DatePicker.DatePickerI18n();
            i18n.setDateFormat("dd/MM/yyyy");
            dateOfBirth.setI18n(i18n);

            status.setLabel("Status");
            status.setItems(Employee.Status.values());
            status.setItemLabelGenerator(s -> switch (s) {
                case ACTIVE -> "Active";
                case ON_LEAVE -> "On leave";
                case INACTIVE -> "Inactive";
            });
            status.addThemeVariants(RadioGroupVariant.AURA_HORIZONTAL);
            status.addClassName("status-radio");

            add(createHeader(), createMainForm(), createRoleSection(), createFooter());
        }

        private Component createHeader() {
            titleHeading.addClassName("form-title");
            serviceLabel.addClassName("form-subtitle");
            var nameBlock = new VerticalLayout(titleHeading, serviceLabel);
            nameBlock.setPadding(false);
            nameBlock.setSpacing(false);

            var header = new HorizontalLayout(nameBlock, tasksBadge);
            header.setWidthFull();
            header.setAlignItems(FlexComponent.Alignment.START);
            header.setJustifyContentMode(FlexComponent.JustifyContentMode.BETWEEN);
            return header;
        }

        private Component createMainForm() {
            var form = new FormLayout();
            form.setResponsiveSteps(new FormLayout.ResponsiveStep("0", 2));
            form.add(firstName, lastName);
            form.add(phone, 2);
            form.add(email, 2);
            form.add(dateOfBirth);
            form.addClassName("main-form");
            return form;
        }

        private Component createRoleSection() {
            var heading = new Span("Role");
            heading.addClassName("section-heading");

            var form = new FormLayout();
            form.setResponsiveSteps(new FormLayout.ResponsiveStep("0", 2));
            form.add(department, jobTitle);
            form.add(status, 2);

            var block = new VerticalLayout(heading, form);
            block.setPadding(false);
            block.setSpacing("var(--vaadin-gap-s)");
            block.addClassName("role-section");
            return block;
        }

        private Component createFooter() {
            var removeBtn = new Button("Remove");
            removeBtn.addThemeVariants(ButtonVariant.TERTIARY, ButtonVariant.ERROR);

            var cancelBtn = new Button("Cancel");
            var saveBtn = new Button("Save changes");
            saveBtn.addThemeVariants(ButtonVariant.PRIMARY);

            var leftActions = new HorizontalLayout(removeBtn);
            var rightActions = new HorizontalLayout(cancelBtn, saveBtn);
            rightActions.setSpacing("var(--vaadin-gap-s)");

            var footer = new HorizontalLayout(leftActions, rightActions);
            footer.setWidthFull();
            footer.setJustifyContentMode(FlexComponent.JustifyContentMode.BETWEEN);
            footer.setAlignItems(FlexComponent.Alignment.CENTER);
            footer.addClassName("form-footer");
            return footer;
        }

        void setEmployee(Employee employee) {
            titleHeading.setText(employee.getFullName());
            serviceLabel.setText(formatService(employee.getJoinedOn()));
            tasksBadge.setText(employee.getAssignedTasks() + " assigned tasks");
            firstName.setValue(nullSafe(employee.getFirstName()));
            lastName.setValue(nullSafe(employee.getLastName()));
            phone.setValue(nullSafe(employee.getPhone()));
            email.setValue(nullSafe(employee.getEmail()));
            dateOfBirth.setValue(employee.getDateOfBirth());
            department.setValue(employee.getDepartment());
            jobTitle.setValue(employee.getJobTitle());
            status.setValue(employee.getStatus());
        }

        private static String nullSafe(String s) {
            return s == null ? "" : s;
        }

        private static String formatService(LocalDate joinedOn) {
            if (joinedOn == null) return "";
            var period = Period.between(joinedOn, LocalDate.now());
            int years = period.getYears();
            int months = period.getMonths();
            var sb = new StringBuilder();
            if (years > 0) sb.append(years).append(years == 1 ? " year " : " years ");
            if (months > 0) sb.append(months).append(months == 1 ? " month " : " months ");
            sb.append("in service");
            return sb.toString();
        }
    }
}
