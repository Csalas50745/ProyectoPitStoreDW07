package com.pitstoredw.domain;
import java.math.BigDecimal;
public class CartItem {
  private Long idProducto; private String nombre; private BigDecimal precio; private int cantidad; private String imagenUrl;
  public Long getIdProducto(){return idProducto;} public void setIdProducto(Long v){idProducto=v;}
  public String getNombre(){return nombre;} public void setNombre(String v){nombre=v;}
  public BigDecimal getPrecio(){return precio;} public void setPrecio(BigDecimal v){precio=v;}
  public int getCantidad(){return cantidad;} public void setCantidad(int v){cantidad=v;}
  public String getImagenUrl(){return imagenUrl;} public void setImagenUrl(String v){imagenUrl=v;}
  public BigDecimal getSubtotal(){return precio!=null? precio.multiply(BigDecimal.valueOf(cantidad)) : BigDecimal.ZERO;}
}
