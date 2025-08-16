package com.pitstoredw.domain;
import jakarta.persistence.*;
import java.io.Serializable;
@Entity @Table(name="producto")
public class Producto implements Serializable {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) @Column(name="id_producto")
  private Long idProducto;
  @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="id_categoria", nullable=false)
  private Categoria categoria;
  @Column(name="descripcion", nullable=false, length=30) private String descripcion;
  @Column(name="detalle", nullable=false, length=1600) private String detalle;
  @Column(name="precio") private Double precio;
  @Column(name="existencias") private Integer existencias;
  @Column(name="imagen", length=1024) private String imagen;
  @Column(name="marca", length=50) private String marca;
  @Column(name="activo") private Boolean activo;
  public Long getIdProducto(){return idProducto;} public void setIdProducto(Long v){idProducto=v;}
  public Categoria getCategoria(){return categoria;} public void setCategoria(Categoria v){categoria=v;}
  public String getDescripcion(){return descripcion;} public void setDescripcion(String v){descripcion=v;}
  public String getDetalle(){return detalle;} public void setDetalle(String v){detalle=v;}
  public Double getPrecio(){return precio;} public void setPrecio(Double v){precio=v;}
  public Integer getExistencias(){return existencias;} public void setExistencias(Integer v){existencias=v;}
  public String getImagen(){return imagen;} public void setImagen(String v){imagen=v;}
  public String getMarca(){return marca;} public void setMarca(String v){marca=v;}
  public Boolean getActivo(){return activo;} public void setActivo(Boolean v){activo=v;}
}
