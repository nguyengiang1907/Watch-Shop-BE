package com.example.WatchShop.controller.payment;

import com.example.WatchShop.model.Users;
import com.example.WatchShop.model.dto.req.PaymentReqDTO;
import com.example.WatchShop.model.dto.res.PaymentResDTO;
import com.example.WatchShop.service.i_service.UserService;
import com.example.WatchShop.util.VnPayConfig;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.*;

@RestController
@RequestMapping("api/vn-pay")
@RequiredArgsConstructor
@Slf4j
public class PaymentController {
    private final UserService userService;

    @PostMapping("/create-payment")
    public ResponseEntity<Object> createPayment(HttpServletRequest request, @RequestBody PaymentReqDTO paymentReqDTO)
            throws UnsupportedEncodingException {
        log.info("createPayment");
        Users user = userService.getUserFromRequest(request).get();
        long amount = paymentReqDTO.getTotal() * 100;
        String vnp_TxnRef = VnPayConfig.getRandomNumber(8);

        Map<String, String> vnp_Params = new HashMap<>();
        vnp_Params.put("vnp_Version", VnPayConfig.vnp_Version);
        vnp_Params.put("vnp_Command", VnPayConfig.vnp_Command);
        vnp_Params.put("vnp_TmnCode", VnPayConfig.vnp_TmnCode);
        vnp_Params.put("vnp_Amount", String.valueOf(amount));
        vnp_Params.put("vnp_CurrCode", "VND");
        vnp_Params.put("vnp_BankCode", "NCB");
        vnp_Params.put("vnp_TxnRef", vnp_TxnRef);
        vnp_Params.put("vnp_OrderInfo", "ThanhToanDonHang");
        vnp_Params.put("vnp_OrderType", "order");
        vnp_Params.put("vnp_Locale", "vn");
        vnp_Params.put("vnp_ReturnUrl", "http://localhost:3000/client/order-result");
        vnp_Params.put("vnp_IpAddr", "127.0.0.1");

        Calendar cld = Calendar.getInstance(TimeZone.getTimeZone("Etc/GMT+7"));
        SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMddHHmmss");
        vnp_Params.put("vnp_CreateDate", formatter.format(cld.getTime()));
        cld.add(Calendar.MINUTE, 30);
        vnp_Params.put("vnp_ExpireDate", formatter.format(cld.getTime()));

        List<String> fieldNames = new ArrayList<>(vnp_Params.keySet());
        Collections.sort(fieldNames);
        StringBuilder hashData = new StringBuilder();
        StringBuilder query = new StringBuilder();

        for (int i = 0; i < fieldNames.size(); i++) {
            String fieldName = fieldNames.get(i);
            String fieldValue = vnp_Params.get(fieldName);
            if (fieldValue != null && !fieldValue.isEmpty()) {
                // hashData KHÔNG encode
                hashData.append(fieldName).append('=').append(fieldValue);
                // query encode
                query.append(URLEncoder.encode(fieldName, StandardCharsets.US_ASCII))
                        .append('=')
                        .append(URLEncoder.encode(fieldValue, StandardCharsets.US_ASCII));
                if (i < fieldNames.size() - 1) {
                    hashData.append('&');
                    query.append('&');
                }
            }
        }

        log.info("=== hashData ===: {}", hashData);
        String vnp_SecureHash = VnPayConfig.hmacSHA512(VnPayConfig.vnp_HashSecret, hashData.toString());
        String paymentUrl = VnPayConfig.vnp_Url + "?" + query + "&vnp_SecureHash=" + vnp_SecureHash;
        log.info("=== paymentUrl ===: {}", paymentUrl);

        PaymentResDTO paymentResDTO = new PaymentResDTO();
        paymentResDTO.setURL(paymentUrl);
        paymentResDTO.setStatus("OK");
        paymentResDTO.setMessage("Successfully");
        return ResponseEntity.status(HttpStatus.OK).body(paymentResDTO);
    }
}