package com.patternforge.patternforge.composite;

import java.util.ArrayList;
import java.util.List;

public class ContainerNode implements DashboardComponent {

    private final String id;

    private final List<DashboardComponent> children =
            new ArrayList<>();

    public ContainerNode(String id) {
        this.id = id;
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public void add(DashboardComponent child) {
        children.add(child);
    }

    @Override
    public void remove(DashboardComponent child) {
        children.remove(child);
    }

    @Override
    public List<DashboardComponent> getChildren() {
        return children;
    }

    @Override
    public String render() {

        StringBuilder result = new StringBuilder();

        result.append("Container : ")
              .append(id);

        for (DashboardComponent child : children) {

            result.append("\n  └─ ")
                  .append(child.render());
        }

        return result.toString();
    }
}