package com.gpse.basis.domain.Canvas;

import com.gpse.basis.domain.Building.Building;
import com.gpse.basis.domain.Building.Floor.Floor;
import jakarta.persistence.*;

/**
 * This entity represents one floorplan.
 */
@Entity
public class Canvas {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(name = "json_state", columnDefinition="CLOB") // define the column as CLOB
    @Lob // Lob annotation is used for handling large data types
    private String jsonState;

    @OneToOne(fetch=FetchType.LAZY,cascade = CascadeType.REMOVE)
    private Floor floor;

    public Canvas(java.lang.String jsonState, Floor floor) {
        this.jsonState = jsonState;
    }

    public Canvas() {

    }



    public java.lang.Long getId() {
        return this.id;
    }

    public void setId(java.lang.Long id) {
        this.id = id;
    }

    public java.lang.String getJsonState() {
        return this.jsonState;
    }

    public void setJsonState(java.lang.String jsonState) {
        this.jsonState = jsonState;
    }
}
