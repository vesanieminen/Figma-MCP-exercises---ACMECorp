package com.example.reports.ui;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.card.Card;
import com.vaadin.flow.component.card.CardVariant;
import com.vaadin.flow.component.combobox.MultiSelectComboBox;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.badge.Badge;
import com.vaadin.flow.component.badge.BadgeVariant;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.component.dependency.StyleSheet;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

import java.util.List;

@Route(value = "reports")
@PageTitle("Reports")
@StyleSheet("reports-view.css")
public class ReportsView extends VerticalLayout {

    public ReportsView() {
        setSizeFull();
        setPadding(false);
        setSpacing(false);

        add(createHeader(), createToolbar(), createBody());
    }

    private Component createHeader() {
        var header = new HorizontalLayout(new H1("Reports"));
        header.setPadding(false);
        header.setWidthFull();
        header.setAlignItems(FlexComponent.Alignment.CENTER);
        header.addClassName("reports-header");
        return header;
    }

    private Component createToolbar() {
        var kpis = new HorizontalLayout(
                createKpi("2026 average sales", "168 640 €"),
                createDivider(),
                createKpi("March 2026 sales", "174 610 €"),
                createDivider(),
                createKpi("February 2026 sales", "127 080 €")
        );
        kpis.setAlignItems(FlexComponent.Alignment.STRETCH);
        kpis.setSpacing("var(--vaadin-gap-l)");

        var newReport = new Button("New report", VaadinIcon.PLUS.create());
        newReport.addClassName("new-report-btn");

        var toolbar = new HorizontalLayout(kpis, newReport);
        toolbar.setWidthFull();
        toolbar.setPadding(false);
        toolbar.setAlignItems(FlexComponent.Alignment.CENTER);
        toolbar.setJustifyContentMode(FlexComponent.JustifyContentMode.BETWEEN);
        toolbar.addClassName("reports-toolbar");
        return toolbar;
    }

    private Component createDivider() {
        var divider = new Div();
        divider.addClassName("kpi-divider");
        return divider;
    }

    private Component createKpi(String label, String value) {
        var labelSpan = new Span(label);
        labelSpan.addClassName("kpi-label");
        var valueSpan = new Span(value);
        valueSpan.addClassName("kpi-value");
        var kpi = new VerticalLayout(labelSpan, valueSpan);
        kpi.setPadding(false);
        kpi.setSpacing(false);
        kpi.setWidth("200px");
        kpi.addClassName("kpi");
        return kpi;
    }

    private Component createBody() {
        var body = new HorizontalLayout(createFiltersPanel(), createReportGrid());
        body.setWidthFull();
        body.setPadding(false);
        body.setSpacing("24px");
        body.expand(body.getComponentAt(1));
        body.setFlexGrow(0, body.getComponentAt(0));
        body.addClassName("reports-body");
        return body;
    }

    private Component createFiltersPanel() {
        var title = new H2("Filters");
        title.addClassName("filters-title");

        var search = new TextField("Free search");
        search.setPrefixComponent(VaadinIcon.SEARCH.create());
        search.setWidthFull();

        var regions = new MultiSelectComboBox<String>("Regions");
        regions.setItems("Nordics", "Central Europe", "Western Europe",
                "Southern Europe", "Eastern Europe", "Baltics");
        regions.setValue(new java.util.LinkedHashSet<>(java.util.List.of("Nordics", "Central Europe")));
        regions.setWidthFull();
        regions.setAutoExpand(com.vaadin.flow.component.combobox.MultiSelectComboBox.AutoExpandMode.BOTH);

        var dateRangeLabel = new Span("Date range");
        dateRangeLabel.addClassName("filter-label");

        var fromDate = new DatePicker();
        fromDate.setPlaceholder("From");
        fromDate.setAriaLabel("From date");
        fromDate.setWidth("100%");
        var toDate = new DatePicker();
        toDate.setPlaceholder("To");
        toDate.setAriaLabel("To date");
        toDate.setWidth("100%");
        fromDate.addValueChangeListener(e -> toDate.setMin(e.getValue()));

        var dash = new Span("-");
        dash.addClassName("date-range-dash");

        var dateRangeRow = new HorizontalLayout(fromDate, dash, toDate);
        dateRangeRow.setAlignItems(FlexComponent.Alignment.CENTER);
        dateRangeRow.setSpacing("var(--vaadin-gap-s)");
        dateRangeRow.setWidthFull();
        dateRangeRow.setFlexGrow(1, fromDate, toDate);
        dateRangeRow.addClassName("date-range-row");

        var dateRangeBlock = new VerticalLayout(dateRangeLabel, dateRangeRow);
        dateRangeBlock.setPadding(false);
        dateRangeBlock.setSpacing("var(--vaadin-gap-xs)");

        var filters = new VerticalLayout(title, search, regions, dateRangeBlock);
        filters.setPadding(false);
        filters.setSpacing("var(--vaadin-gap-m)");
        filters.setWidth("300px");
        filters.addClassName("reports-filters");
        return filters;
    }

    private Component createReportGrid() {
        var grid = new Div();
        grid.addClassName("reports-grid");
        sampleReports().forEach(r -> grid.add(createReportCard(r)));
        return grid;
    }

    private Card createReportCard(ReportItem report) {
        var card = new Card();
        card.addThemeVariants(CardVariant.OUTLINED, CardVariant.COVER_MEDIA);

        var image = new Image(report.imageUrl(), report.title() + " photo");
        image.addClassName("card-image");
        card.setMedia(image);

        card.setTitle(new Div(report.title()));
        card.setSubtitle(new Div(report.subtitle()));

        if (report.unread()) {
            var badge = new Badge("Unread");
            badge.addThemeVariants(BadgeVariant.SUCCESS);
            card.setHeaderSuffix(badge);
        }
        return card;
    }

    private record ReportItem(String title, String subtitle, String imageUrl, boolean unread) {
    }

    // Sample data — replace with real service call
    private List<ReportItem> sampleReports() {
        return List.of(
                new ReportItem("Deutschland", "March 2026", "icons/reports/card-de-mar.png", true),
                new ReportItem("Czechia", "March 2026", "icons/reports/card-cz-mar.png", true),
                new ReportItem("Sweden", "March 2026", "icons/reports/card-se-mar.png", false),
                new ReportItem("Austria", "March 2026", "icons/reports/card-at-mar.png", false),
                new ReportItem("Finland", "March 2026", "icons/reports/card-fi-mar.png", false),
                new ReportItem("Deutschland", "February 2026", "icons/reports/card-de-feb.png", false),
                new ReportItem("Czechia", "February 2026", "icons/reports/card-cz-feb.png", false),
                new ReportItem("Norway", "February 2026", "icons/reports/card-no-feb.png", false),
                new ReportItem("Sweden", "February 2026", "icons/reports/card-se-feb.png", false),
                new ReportItem("Austria", "January 2026", "icons/reports/card-at-jan.png", false),
                new ReportItem("Finland", "January 2026", "icons/reports/card-fi-jan.png", false)
        );
    }
}
