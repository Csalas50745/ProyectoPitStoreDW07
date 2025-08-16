package com.pitstoredw.domain;
import jakarta.persistence.*;
import java.io.Serializable;
@Entity @Table(name="categoria")
public class Categoria implements Serializable {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) @Column(name="id_categoria")
  private Long idCategoria;
  @Column(name="descripcion", nullable=false, length=30) private String descripcion;
  @Column(name="imagen", length=1024) private String imagen;
  @Column(name="activo") private Boolean activo;
  public Long getIdCategoria(){return idCategoria;} public void setIdCategoria(Long v){idCategoria=v;}
  public String getDescripcion(){return descripcion;} public void setDescripcion(String v){descripcion=v;}
  public String getImagen(){return imagen;} public void setImagen(String v){imagen=v;}
  public Boolean getActivo(){return activo;} public void setActivo(Boolean v){activo=v;}
}
