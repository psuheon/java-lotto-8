package lotto.view;

import lotto.Lotto;
import lotto.model.Customer;

import java.util.ArrayList;

public class OutputView {
    public static void printDrawedLottoList(Customer customer) {
        System.out.println("\n" + customer.drawedLotto.size() + "개를 구매했습니다.");
        for(Lotto lotto : customer.drawedLotto) {
            lotto.printLottoNumbers();
        }
        System.out.println();
    }
}
