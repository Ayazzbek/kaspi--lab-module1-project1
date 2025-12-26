package kz.lab.project1;

public class TransactionService implements TransactionInterface {

    private final TransactionMode mode;

    public TransactionService(TransactionMode mode) {
        this.mode = mode;
    }

    @Override
    public String startTransaction(String cardNumber, long amount) {
        return ApiService.getInstance().start(cardNumber, amount);
    }

    @Override
    public String completeTransaction(String transactionId, boolean success) {
        switch (mode) {
            case MODE1:
                return ApiService.getInstance().completeMode1(transactionId, success);
            case MODE2:
                return ApiService.getInstance().completeMode2(transactionId, success);
            default:
                throw new IllegalStateException("Unknown mode: " + mode);
        }
    }
}
