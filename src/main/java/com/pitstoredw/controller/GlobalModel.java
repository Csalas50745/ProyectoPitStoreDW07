package com.pitstoredw.controller;
import com.pitstoredw.domain.CartItem;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;
import jakarta.servlet.http.HttpSession;
import java.util.List;
@ControllerAdvice
public class GlobalModel {
  @ModelAttribute("cartCount")
  public int cartCount(HttpSession session){
    @SuppressWarnings("unchecked")
    List<CartItem> cart = (List<CartItem>) session.getAttribute("CART");
    if(cart==null) return 0;
    return cart.stream().mapToInt(CartItem::getCantidad).sum();
  }
}
