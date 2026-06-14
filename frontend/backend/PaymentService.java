package com.novacart.service;

import com.razorpay.*;

import org.json.JSONObject;

import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    private static final String KEY_ID = "YOUR_KEY_ID";
    private static final String KEY_SECRET = "YOUR_SECRET";

    public String createOrder(int amount) throws Exception {

        RazorpayClient client =
                new RazorpayClient(KEY_ID, KEY_SECRET);

        JSONObject orderRequest = new JSONObject();

        orderRequest.put("amount", amount * 100);

        orderRequest.put("currency", "INR");

        orderRequest.put("payment_capture", 1);

        Order order =
                client.orders.create(orderRequest);

        return order.toString();
    }
}