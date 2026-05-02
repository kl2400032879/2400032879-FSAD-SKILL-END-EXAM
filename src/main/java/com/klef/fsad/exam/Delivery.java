package com.klef.fsad.exam;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "delivery")
public class Delivery {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;

    @Temporal(TemporalType.DATE)
    private Date date;

    private String status;

    public Delivery() {}

    public Delivery(String name, Date date, String status) {
        this.name = name;
        this.date = date;
        this.status = status;
    }

    // getters & setters
}