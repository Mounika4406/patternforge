package com.patternforge.patternforge.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.patternforge.patternforge.composite.ContainerNode;
import com.patternforge.patternforge.composite.DashboardComponent;
import com.patternforge.patternforge.composite.WidgetNode;

@Service
public class DashboardTreeService {

    private final Map<String, DashboardComponent> nodes =
            new HashMap<>();

    public DashboardComponent createContainer(String id) {

        ContainerNode container = new ContainerNode(id);

        nodes.put(id, container);

        return container;
    }

    public DashboardComponent createWidget(String id) {

        WidgetNode widget = new WidgetNode(id);

        nodes.put(id, widget);

        return widget;
    }

    public Map<String, DashboardComponent> getAllNodes() {
        return nodes;
    }

    public String renderAll() {

        StringBuilder result = new StringBuilder();

        for (DashboardComponent node : nodes.values()) {

            result.append(node.render())
                    .append("\n");
        }

        return result.toString();
    }
    public String addChild(String containerId, String childId) {

    DashboardComponent container =
            nodes.get(containerId);

    DashboardComponent child =
            nodes.get(childId);

    if (container == null || child == null) {
        return "Container or Child not found";
    }

    if (!(container instanceof ContainerNode containerNode)) {
        return "Target is not a container";
    }

    if (containerId.equals(childId)) {
        return "Circular reference detected";
    }

    if (isDescendant(container, child)) {
    return "Circular reference detected";
}

    containerNode.add(child);

    return "Child Added Successfully";
}
private boolean isDescendant(
        DashboardComponent current,
        DashboardComponent target) {

    if (current == target) {
        return true;
    }

    for (DashboardComponent child :
            current.getChildren()) {

        if (isDescendant(child, target)) {
            return true;
        }
    }

    return false;
}

    
}