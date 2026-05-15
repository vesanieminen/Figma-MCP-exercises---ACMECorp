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
        var toDate = new DatePicker();
        toDate.setPlaceholder("To");
        toDate.setAriaLabel("To date");
        fromDate.addValueChangeListener(e -> toDate.setMin(e.getValue()));

        var dash = new Span("-");
        dash.addClassName("date-range-dash");

        var dateRangeRow = new HorizontalLayout(fromDate, dash, toDate);
        dateRangeRow.setAlignItems(FlexComponent.Alignment.CENTER);
        dateRangeRow.setSpacing("var(--vaadin-gap-s)");
        dateRangeRow.setWidthFull();
        dateRangeRow.setFlexGrow(1, fromDate, toDate);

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
                new ReportItem("Deutschland", "March 2026",
                        "https://images.unsplash.com/photo-1528728329032-2972f65dfb3f?w=640&q=70", true), // Berlin TV tower
                new ReportItem("Czechia", "March 2026",
                        "https://images.unsplash.com/photo-1519677100203-a0e668c92439?w=640&q=70", true), // Prague Charles Bridge
                new ReportItem("Sweden", "March 2026",
                        "https://images.unsplash.com/photo-1509356843151-3e7d96241e11?w=640&q=70", false), // Stockholm sunset
                new ReportItem("Austria", "March 2026",
                        "https://images.unsplash.com/photo-1516550893923-42d28e5677af?w=640&q=70", false), // Vienna
                new ReportItem("Finland", "March 2026",
                        "https://images.unsplash.com/photo-1538332576228-eb5b4c4de6f5?w=640&q=70", false), // Helsinki cathedral
                new ReportItem("Deutschland", "February 2026",
                        "https://images.unsplash.com/photo-1560969184-10fe8719e047?w=640&q=70", false), // Berlin Reichstag
                new ReportItem("Czechia", "February 2026",
                        "https://images.unsplash.com/photo-1592906209472-a36b1f3782ef?w=640&q=70", false), // Prague rooftops
                new ReportItem("Norway", "February 2026",
                        "https://images.unsplash.com/photo-1513519245088-0e12902e5a38?w=640&q=70", false), // Oslo
                new ReportItem("Sweden", "February 2026",
                        "https://images.unsplash.com/photo-1568797629192-789acf8e4df3?w=640&q=70", false), // Stockholm Gamla Stan
                new ReportItem("Austria", "January 2026",
                        "https://images.unsplash.com/photo-1573599852326-2d4da0bbe613?w=640&q=70", false), // Vienna
                new ReportItem("Finland", "January 2026",
                        "https://images.unsplash.com/photo-1565452344518-47faca79dc69?w=640&q=70", false) // Helsinki
        );
    }
}
