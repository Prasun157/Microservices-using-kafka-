package com.trialproject.Firstproject.Model;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;
import org.hibernate.annotations.ColumnDefault;

import java.time.DateTimeException;
import java.util.Date;

@Entity
@Data
public class todo {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;
    private String name;


    private Boolean status = false;

    private Date date;


}
