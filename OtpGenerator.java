import java.security.SecureRandom;
import java.time.Instant;
import java.util.Scanner;

public class OtpGenerator {
    public static void main(String[] args) {
        int otp = 100000 + new SecureRandom().nextInt(900000);
        Instant expiry = Instant.now().plusSeconds(30);
        System.out.println("Your OTP: " + otp); // demo only

        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < 3; i++) {
            int input = sc.nextInt();

            if (Instant.now().isAfter(expiry)) {
                System.out.println("Expired");
                return;
            }
            if (input == otp) {
                System.out.println("Verified");
                return;
            }
            System.out.println("Wrong OTP");
        }
        System.out.println("Blocked");
    }
}
