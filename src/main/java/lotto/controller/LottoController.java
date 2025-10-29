package lotto.controller;

import lotto.Lotto;
import lotto.model.Customer;
import lotto.parser.NumberParser;
import lotto.parser.NumbersParser;
import lotto.view.InputView;

public class LottoController {
    public void start() {
        String moneyInput = InputView.getMoney();
        Customer customer = new Customer(Integer.parseInt(moneyInput));

        String winnerNumbersInput = InputView.getLottoNumbers();
        Lotto winningLotto = new Lotto(NumbersParser.parse(winnerNumbersInput));

        int bonusNumber = NumberParser.parse(InputView.getBonusNumber());

    }
}
