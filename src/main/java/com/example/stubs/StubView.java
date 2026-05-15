package com.example.stubs;

import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public abstract class StubView extends VerticalLayout {
    protected StubView(String title) {
        setSizeFull();
        setPadding(true);
        add(new H1(title));
    }
}
