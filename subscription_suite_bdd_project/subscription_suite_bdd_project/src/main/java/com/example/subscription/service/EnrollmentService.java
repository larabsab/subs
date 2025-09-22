package com.example.subscription.service;

import org.springframework.stereotype.Service;
import com.example.subscription.domain.BusinessRules;
import com.example.subscription.domain.Student;

@Service
public class EnrollmentService {

    /** Matricula em courseId.
     *  Se useVoucher == true, tenta usar voucher; senão, usa crédito.
     */
    public void enroll(Student student, String courseId, boolean useVoucher) {
        if (useVoucher) {
            student.enrollWithVoucher(courseId);
        } else {
            student.enrollWithCredit(courseId);
        }
    }

    /** Converte moedas em créditos na razão 3:1 (configurada em BusinessRules). */
    public void convertCoinsToCredits(Student student) {
        int coins = student.getCoins();
        int toConvert = coins / BusinessRules.COINS_PER_CREDIT; // 3 -> 1 crédito
        if (toConvert > 0) {
            student.consumeCoins(toConvert * BusinessRules.COINS_PER_CREDIT);
            student.addCredits(toConvert);
        }
    }
}
