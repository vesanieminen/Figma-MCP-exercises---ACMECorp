package com.example.base.ui;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.avatar.Avatar;
import com.vaadin.flow.component.avatar.AvatarVariant;
import com.vaadin.flow.component.dependency.StyleSheet;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.SvgIcon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.sidenav.SideNav;
import com.vaadin.flow.component.sidenav.SideNavItem;
import com.vaadin.flow.router.Layout;
import com.vaadin.flow.server.StreamResource;
import com.vaadin.flow.server.streams.DownloadHandler;

import com.example.employees.ui.EmployeeListView;
import com.example.reports.ui.ReportsView;
import com.example.stubs.AccessManagementView;
import com.example.stubs.DashboardView;
import com.example.stubs.DeliveriesView;
import com.example.stubs.OrdersView;
import com.example.stubs.PayrollView;
import com.example.stubs.SettingsView;
import com.example.stubs.UtilisationView;

@Layout
@StyleSheet("main-layout.css")
public final class MainLayout extends AppLayout {

    MainLayout() {
        addClassName("acme-shell");
        setPrimarySection(Section.DRAWER);

        var drawer = new VerticalLayout();
        drawer.setSizeFull();
        drawer.setPadding(false);
        drawer.setSpacing(false);
        drawer.addClassName("drawer-inner");

        drawer.add(createLogo(), createNav());
        drawer.addAndExpand(createSpacer());
        drawer.add(createUserButton());
        addToDrawer(drawer);
    }

    private Component createLogo() {
        var icon = new SvgIcon("icons/acme-logo.svg");
        icon.addClassName("acme-logo");
        var logo = new Div(icon);
        logo.addClassName("logo-container");
        return logo;
    }

    private Component createNav() {
        var nav = new VerticalLayout();
        nav.setPadding(false);
        nav.setSpacing(false);
        nav.addClassName("acme-nav");

        // Top item
        var dashboard = new SideNav();
        dashboard.addItem(item("Dashboard", DashboardView.class, VaadinIcon.HOME_O));
        nav.add(dashboard);

        nav.add(section("Sales", new SideNavItem[]{
                item("Orders", OrdersView.class, VaadinIcon.CLIPBOARD_TEXT),
                item("Deliveries", DeliveriesView.class, VaadinIcon.TRUCK),
                item("Reports", ReportsView.class, VaadinIcon.CHART_LINE)
        }));

        nav.add(section("Resources", new SideNavItem[]{
                item("Employees", EmployeeListView.class, VaadinIcon.USERS),
                item("Utilisation", UtilisationView.class, VaadinIcon.CALENDAR),
                item("Payroll", PayrollView.class, VaadinIcon.WALLET)
        }));

        nav.add(section("Admin", new SideNavItem[]{
                item("Access management", AccessManagementView.class, VaadinIcon.KEY_O),
                item("Settings", SettingsView.class, VaadinIcon.COG)
        }));

        return nav;
    }

    private Component section(String label, SideNavItem[] items) {
        var heading = new Span(label);
        heading.addClassName("nav-section-label");

        var nav = new SideNav();
        for (var i : items) nav.addItem(i);

        var block = new VerticalLayout(heading, nav);
        block.setPadding(false);
        block.setSpacing(false);
        block.addClassName("nav-section");
        return block;
    }

    private SideNavItem item(String label, Class<? extends com.vaadin.flow.component.Component> view, VaadinIcon icon) {
        var ic = icon.create();
        ic.addClassName("nav-item-icon");
        return new SideNavItem(label, view, ic);
    }

    private Component createSpacer() {
        var spacer = new Div();
        spacer.addClassName("nav-spacer");
        return spacer;
    }

    private Component createUserButton() {
        var avatar = new Avatar("Firstname Lastname");
        avatar.setAbbreviation("FL");
        avatar.addClassName("user-avatar");

        var name = new Span("Firstname Lastname");
        name.addClassName("user-name");

        var chevron = VaadinIcon.CHEVRON_DOWN.create();
        chevron.addClassName("user-chevron");

        var btn = new HorizontalLayout(avatar, name, chevron);
        btn.setAlignItems(FlexComponent.Alignment.CENTER);
        btn.setSpacing(false);
        btn.setWidthFull();
        btn.addClassName("user-button");
        btn.expand(name);
        return btn;
    }
}
