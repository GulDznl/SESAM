package com.gpse.basis.domain.to_do_item;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Entity
public class TodoItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private Long id;

    @Column
    private String type;

    @Column
    private String date;

    @ElementCollection
    @CollectionTable(name = "actions_strings")
    @Column(name = "actions")
    private List<String> actions = new ArrayList<>();

    public TodoItem() {

    }

    public void setDate(String date) {
        this.date = date;
    }

    public List<String> getActions() {
        return actions;
    }

    public void setActions(List<String> actions) {
        this.actions = actions;
    }

    public TodoItem(Long id, String type) {
        this.id = id;
        this.type = type;
        this.date = today();
        if(type.equals("UnlockUser")) {
            this.actions.add("accept");
            this.actions.add("reject");
            //don't think info button is needed here
            //this.actions.add("info");
        }
        if(type.equals("IssuerRequest")) {
            this.actions.add("acceptIssuerRequest");
            this.actions.add("rejectIssuerRequest");
        }
    }

    public Long getId() {
        return id;
    }
    public String getDate() {
        return date;
    }

    public String getType() {
        return type;
    }

    // current date
    private String today() {
        return LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));

    }
}
