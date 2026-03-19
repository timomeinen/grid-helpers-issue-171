package com.example.examplefeature.ui;

import com.example.base.ui.ViewToolbar;
import com.example.examplefeature.Task;
import com.flowingcode.vaadin.addons.gridhelpers.GridHelper;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.GridVariant;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.dom.Style;
import com.vaadin.flow.router.Menu;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import org.jspecify.annotations.NonNull;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.List;
import java.util.Optional;

@Route("")
@PageTitle("Task List")
@Menu(order = 0, icon = "vaadin:clipboard-check", title = "Task List")
class TaskListView extends VerticalLayout {

    TaskListView() {
        var dateTimeFormatter = DateTimeFormatter.ofLocalizedDateTime(FormatStyle.MEDIUM).withLocale(getLocale())
                .withZone(ZoneId.systemDefault());
        var dateFormatter = DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM).withLocale(getLocale());

        var taskGrid = new Grid<Task>();
        taskGrid.setItems(sampleTasks());
        taskGrid.addColumn(Task::getDescription).setHeader("Description");
        taskGrid.addColumn(task -> Optional.ofNullable(task.getDueDate()).map(dateFormatter::format).orElse("Never"))
                .setHeader("Due Date");
        taskGrid.addColumn(task -> dateTimeFormatter.format(task.getCreationDate())).setHeader("Creation Date");
        taskGrid.setSizeFull();
        taskGrid.addThemeVariants(GridVariant.LUMO_NO_BORDER);

        var denseCheckbox = createGridHelperDenseCheckbox(taskGrid);

        setSizeFull();
        setPadding(false);
        setSpacing(false);
        getStyle().setOverflow(Style.Overflow.HIDDEN);

        add(new ViewToolbar("Task List", denseCheckbox));
        add(taskGrid);
    }

    private static @NonNull Checkbox createGridHelperDenseCheckbox(Grid<Task> taskGrid) {
        var denseCheckbox = new Checkbox("Dense");
        denseCheckbox.addValueChangeListener(event -> {
            if (event.getValue()) {
                taskGrid.addThemeName(GridHelper.DENSE_THEME);
            } else {
                taskGrid.removeThemeName(GridHelper.DENSE_THEME);
            }
        });
        return denseCheckbox;
    }

    private static List<Task> sampleTasks() {
        return List.of(
                new Task("Buy groceries", Instant.parse("2026-03-01T10:00:00Z"), LocalDate.of(2026, 3, 20)),
                new Task("Write report", Instant.parse("2026-03-05T09:00:00Z"), LocalDate.of(2026, 3, 25)),
                new Task("Call dentist", Instant.parse("2026-03-10T14:00:00Z"), null),
                new Task("Fix bug #171", Instant.parse("2026-03-15T11:00:00Z"), LocalDate.of(2026, 3, 19)),
                new Task("Review PR", Instant.parse("2026-03-16T16:00:00Z"), null),
                new Task("Update docs", Instant.parse("2026-03-17T08:30:00Z"), LocalDate.of(2026, 3, 31)),
                new Task("Deploy to staging", Instant.parse("2026-03-18T13:00:00Z"), LocalDate.of(2026, 3, 22)),
                new Task("Team standup", Instant.parse("2026-03-19T08:00:00Z"), null)
        );
    }
}
