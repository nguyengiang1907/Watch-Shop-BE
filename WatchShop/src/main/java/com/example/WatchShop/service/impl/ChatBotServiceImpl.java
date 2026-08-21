package com.example.WatchShop.service.impl;

import com.example.WatchShop.service.i_service.IChatBotService;
import org.springframework.stereotype.Service;
import java.util.LinkedHashMap;
import java.util.Map;

@Service
public class ChatBotServiceImpl implements IChatBotService {

    private final Map<String, String> responses = new LinkedHashMap<>();

    public ChatBotServiceImpl() {
        // ===== CHÀO HỎI =====
        responses.put("xin chào",       "Xin chào! Tôi có thể giúp gì cho bạn? 😊");
        responses.put("hello",           "Xin chào! Tôi có thể giúp gì cho bạn? 😊");
        responses.put("hi",              "Xin chào! Tôi có thể giúp gì cho bạn? 😊");
        responses.put("chào",            "Xin chào! Tôi có thể giúp gì cho bạn? 😊");
        responses.put("alo",             "Xin chào! Tôi có thể giúp gì cho bạn? 😊");

        // ===== SẢN PHẨM =====
        responses.put("đồng hồ casio",   "Casio là thương hiệu Nhật Bản nổi tiếng với độ bền cao. Xem tại trang sản phẩm nhé!");
        responses.put("đồng hồ apple",   "Apple Watch có nhiều tính năng theo dõi sức khỏe hiện đại. Xem tại trang sản phẩm!");
        responses.put("đồng hồ samsung", "Samsung Galaxy Watch thiết kế đẹp, tích hợp nhiều tính năng thông minh!");
        responses.put("đồng hồ garmin",  "Garmin chuyên đồng hồ thể thao, GPS cao cấp. Xem tại trang sản phẩm!");
        responses.put("smartwatch",      "Chúng tôi có đầy đủ các dòng smartwatch: Apple, Samsung, Garmin. Xem tại trang sản phẩm!");
        responses.put("sản phẩm",        "Chúng tôi có hơn 500+ mẫu đồng hồ chính hãng. Xem tại trang sản phẩm nhé!");
        responses.put("hàng mới",        "Sản phẩm mới cập nhật liên tục, theo dõi trang chủ để không bỏ lỡ!");
        responses.put("còn hàng",        "Vui lòng xem trực tiếp trang sản phẩm để kiểm tra tình trạng hàng.");

        // ===== GIÁ CẢ =====
        responses.put("giá",             "Chúng tôi cam kết giá thấp hơn 30–90% so với thị trường. Xem giá tại trang sản phẩm!");
        responses.put("bao nhiêu tiền",  "Vui lòng xem giá chi tiết tại trang sản phẩm hoặc liên hệ hotline để được tư vấn.");
        responses.put("rẻ không",        "Chúng tôi cam kết giá tốt nhất thị trường, thấp hơn 30–90% so với cửa hàng thông thường!");
        responses.put("giá tốt",         "Chúng tôi luôn có giá tốt và nhiều chương trình khuyến mãi hấp dẫn!");

        // ===== ĐẶT HÀNG =====
        responses.put("đặt hàng",        "Bạn có thể đặt hàng trực tiếp trên website. Chọn sản phẩm → Thêm vào giỏ → Thanh toán!");
        responses.put("mua hàng",        "Bạn có thể mua hàng trực tiếp trên website. Chọn sản phẩm → Thêm vào giỏ → Thanh toán!");
        responses.put("giỏ hàng",        "Vào mục giỏ hàng để xem và quản lý sản phẩm đã chọn.");
        responses.put("hủy đơn",         "Để hủy đơn hàng, vui lòng liên hệ hotline: +84 0984203849 trong vòng 24h sau khi đặt.");
        responses.put("trạng thái đơn",  "Vui lòng đăng nhập và vào mục 'Đơn hàng của tôi' để kiểm tra trạng thái.");
        responses.put("đơn hàng",        "Vui lòng đăng nhập và vào mục 'Đơn hàng của tôi' để xem thông tin đơn hàng.");

        // ===== VẬN CHUYỂN =====
        responses.put("giao hàng",       "Chúng tôi giao hàng toàn quốc trong 2–5 ngày làm việc.");
        responses.put("ship",            "Chúng tôi giao hàng toàn quốc trong 2–5 ngày làm việc.");
        responses.put("vận chuyển",      "Chúng tôi giao hàng toàn quốc trong 2–5 ngày làm việc.");
        responses.put("phí ship",        "Miễn phí vận chuyển cho đơn hàng từ 500.000 VNĐ trở lên!");
        responses.put("bao lâu",         "Thời gian giao hàng từ 2–5 ngày làm việc tùy khu vực.");
        responses.put("nhanh không",     "Thời gian giao hàng từ 2–5 ngày làm việc. Có hỗ trợ giao nhanh tại TP lớn!");

        // ===== THANH TOÁN =====
        responses.put("thanh toán",      "Hỗ trợ: COD, chuyển khoản ngân hàng, VNpay.");
        responses.put("vnpay",            "Chúng tôi hỗ trợ thanh toán qua ví VNpay.");
        responses.put("cod",             "Hỗ trợ thanh toán khi nhận hàng (COD) toàn quốc.");
        responses.put("chuyển khoản",    "Hỗ trợ chuyển khoản ngân hàng. Liên hệ hotline để lấy số tài khoản.");
        responses.put("trả góp",         "Hiện tại chúng tôi chưa hỗ trợ trả góp. Liên hệ hotline để biết thêm chi tiết.");

        // ===== BẢO HÀNH & ĐỔI TRẢ =====
        responses.put("bảo hành",        "Sản phẩm được bảo hành 12 tháng chính hãng.");
        responses.put("đổi trả",         "Đổi trả trong 7 ngày nếu sản phẩm lỗi từ nhà sản xuất.");
        responses.put("hoàn tiền",       "Hoàn tiền 100% nếu sản phẩm lỗi do nhà sản xuất trong 7 ngày.");
        responses.put("sản phẩm lỗi",    "Nếu sản phẩm bị lỗi, liên hệ hotline: +84 0984203849 để được hỗ trợ đổi trả ngay!");
        responses.put("chính hãng",      "100% sản phẩm chính hãng, có tem chống hàng giả và đầy đủ giấy tờ bảo hành.");

        // ===== TÀI KHOẢN =====
        responses.put("đăng ký",         "Bạn có thể đăng ký tài khoản tại trang Đăng ký. Chỉ cần email và mật khẩu!");
        responses.put("đăng nhập",       "Bạn có thể đăng nhập tại trang Đăng nhập bằng email và mật khẩu đã đăng ký.");
        responses.put("quên mật khẩu",   "Vào trang Đăng nhập → chọn 'Quên mật khẩu' để lấy lại qua email.");
        responses.put("đổi mật khẩu",    "Đăng nhập → vào Trang cá nhân → chọn 'Đổi mật khẩu'.");

        // ===== KHUYẾN MÃI =====
        responses.put("khuyến mãi",      "Xem ưu đãi mới nhất tại trang chủ hoặc đăng ký nhận bản tin!");
        responses.put("giảm giá",        "Thường xuyên có chương trình giảm giá, theo dõi trang chủ nhé!");
        responses.put("sale",            "Chúng tôi thường xuyên có sale lớn. Theo dõi trang chủ để không bỏ lỡ!");
        responses.put("mã giảm giá",     "Đăng ký nhận bản tin để nhận mã giảm giá độc quyền từ Watch Shop!");
        responses.put("voucher",         "Đăng ký nhận bản tin để nhận voucher độc quyền từ Watch Shop!");

        // ===== LIÊN HỆ & HỖ TRỢ =====
        responses.put("liên hệ",         "Hotline: +84 0984203849 | Email: watchshop099@gmail.com");
        responses.put("hotline",         "Hotline: +84 0984203849 (8:00–17:00, T2–T6)");
        responses.put("email",           "Email hỗ trợ: watchshop099@gmail.com");
        responses.put("địa chỉ",         "Cửa hàng tại: 137 Nguyễn Thị Thập, TP. Đà Nẵng.");
        responses.put("cửa hàng",        "Cửa hàng tại: 137 Nguyễn Thị Thập, TP. Đà Nẵng. Mở cửa T2–T6: 8:00–17:00.");
        responses.put("giờ làm việc",    "Chúng tôi làm việc T2–T6: 8:00–17:00, T7: 8:00–12:00.");
        responses.put("hỗ trợ",          "Bạn cần hỗ trợ gì? Hotline: +84 0984203849 hoặc Email: watchshop099@gmail.com");

        // ===== KẾT THÚC =====
        responses.put("tạm biệt",        "Tạm biệt! Chúc bạn mua sắm vui vẻ 👋");
        responses.put("bye",             "Tạm biệt! Chúc bạn mua sắm vui vẻ 👋");
        responses.put("cảm ơn",          "Cảm ơn bạn đã tin tưởng Watch Shop! ❤️");
        responses.put("ok",              "Vâng! Bạn cần hỗ trợ thêm gì không? 😊");
        responses.put("được rồi",        "Vui lòng liên hệ nếu cần hỗ trợ thêm. Chúc bạn mua sắm vui vẻ! 😊");

        // ===== ĐĂNG NHẬP / TÀI KHOẢN =====
        responses.put("đăng ký",              "Bạn có thể đăng ký tại trang Đăng ký. Chỉ cần email và mật khẩu!");
        responses.put("tạo tài khoản",        "Vào trang Đăng ký để tạo tài khoản mới. Hoàn toàn miễn phí!");
        responses.put("đăng nhập",            "Vào trang Đăng nhập, nhập email và mật khẩu đã đăng ký.");
        responses.put("không đăng nhập được", "Kiểm tra lại email/mật khẩu. Nếu quên mật khẩu chọn 'Quên mật khẩu' để lấy lại qua email.");
        responses.put("sai mật khẩu",         "Bạn có thể chọn 'Quên mật khẩu' tại trang đăng nhập để đặt lại qua email.");
        responses.put("quên mật khẩu",        "Vào trang Đăng nhập → chọn 'Quên mật khẩu' → nhập email → kiểm tra hộp thư.");
        responses.put("không nhận được email","Kiểm tra hòm thư spam/junk. Nếu vẫn không thấy liên hệ hotline: +84 0984203849.");
        responses.put("đổi mật khẩu",         "Đăng nhập → vào Trang cá nhân → chọn 'Đổi mật khẩu'.");
        responses.put("đổi email",            "Hiện tại chưa hỗ trợ đổi email. Liên hệ hotline: +84 0984203849 để được hỗ trợ.");
        responses.put("tài khoản bị khóa",    "Tài khoản bị khóa do vi phạm chính sách. Liên hệ hotline: +84 0984203849 để mở khóa.");
        responses.put("bị vô hiệu hóa",       "Tài khoản bị vô hiệu hóa. Liên hệ hotline: +84 0984203849 để được hỗ trợ.");
        responses.put("đăng xuất",            "Nhấn vào avatar góc trên bên phải → chọn 'Đăng xuất'.");
        responses.put("cập nhật thông tin",   "Đăng nhập → vào Trang cá nhân → chỉnh sửa thông tin → lưu lại.");
        responses.put("đổi số điện thoại",    "Đăng nhập → vào Trang cá nhân → cập nhật số điện thoại mới.");
        responses.put("xóa tài khoản",        "Để xóa tài khoản, vui lòng liên hệ hotline: +84 0984203849 để được hỗ trợ.");
    }

    @Override
    public String getResponse(String userMessage) {
        String msg = userMessage.toLowerCase().trim();
        for (Map.Entry<String, String> entry : responses.entrySet()) {
            if (msg.contains(entry.getKey())) {
                return entry.getValue();
            }
        }
        return "Xin lỗi, tôi chưa hiểu câu hỏi của bạn. 🙏\n" +
                "Vui lòng liên hệ hotline: +84 0984203849 để được hỗ trợ trực tiếp.";
    }
}