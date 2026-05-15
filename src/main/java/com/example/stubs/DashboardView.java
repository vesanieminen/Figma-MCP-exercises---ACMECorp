package com.example.stubs;

import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@Route("dashboard")
@PageTitle("Dashboard")
public class DashboardView extends StubView {
    public DashboardView() { super("Dashboard"); }
}
