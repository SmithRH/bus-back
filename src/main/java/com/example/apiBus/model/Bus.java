package com.example.apiBus.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.ZonedDateTime;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name ="bus")
public class Bus {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    @Column (name = "bus_id",  nullable = false, updatable = false)
    private  Long id;

    @Column (name = "numero_bus",  nullable = false, updatable = false)
    private  Integer numeroBus;

    @Column (name = "placa",  nullable = false, length = 7, unique = true)
    private  String placa;

    @Column (name = "fecha_creacion",  columnDefinition = "timestamp with time zone default now()")
    private ZonedDateTime fechaCreacion;

    @Column (name = "caracteristicas",  columnDefinition = "TEXT")
    private String caracteristicas;

    @Column(name = "activo", nullable = false)
    private Boolean activo = true;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "marca_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_bus_marca"))
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private Marca marca;
}
