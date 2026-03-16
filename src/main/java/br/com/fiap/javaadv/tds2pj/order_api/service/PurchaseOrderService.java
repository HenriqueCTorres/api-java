package br.com.fiap.javaadv.tds2pj.order_api.service;

import br.com.fiap.javaadv.tds2pj.order_api.domainmodel.entity.OrderStatus;
import br.com.fiap.javaadv.tds2pj.order_api.domainmodel.entity.PurchaseOrder;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.awt.print.Pageable;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@Service
public class PurchaseOrderService {
    public PurchaseOrder create(PurchaseOrder purchaseOrder) {
        System.out.println("Faz de conta que criou isso aí!");
        purchaseOrder.setId(1L);
        return purchaseOrder;
    }

    public PurchaseOrder update(PurchaseOrder purchaseOrder) {
        System.out.println("Faz de conta que criou isso aí!");
        return purchaseOrder;
    }

    public void remove(Long id) {
        System.out.println("Faz de conta que deletou isso aí!");
    }

    public PurchaseOrder findById(Long id) {
        return new PurchaseOrder(id, null, null, null, null);
    }

    public Page findAllPaged(Pageable pageable) {
        return null;
    }

    public Page<PurchaseOrder> search(String customerName, OrderStatus status, BigDecimal minTotal, Pageable pageable) {
        return null;
    }
}
