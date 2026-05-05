package service;

import model.PaymentCard;
import util.FileDatabase;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class PaymentCardService {

    private static final String FILE_NAME = "payment_card.txt";

    // Add New Payment Card
    public boolean addPaymentCard(PaymentCard card) {
        card.setCardId(FileDatabase.getNextId(FILE_NAME));
        card.setAddedOn(new Timestamp(System.currentTimeMillis()));
        String[] record = {
                String.valueOf(card.getCardId()),
                String.valueOf(card.getUserId()),
                card.getCardholderName(),
                card.getCardNumberLast4(),
                card.getCardType(),
                String.valueOf(card.getExpiryMonth()),
                String.valueOf(card.getExpiryYear()),
                String.valueOf(card.getAddedOn().getTime()),
                String.valueOf(card.isDefaultCard())
        };
        return FileDatabase.addRecord(FILE_NAME, record);
    }

    // Update Payment Card
    public boolean updatePaymentCard(PaymentCard card) {
        String[] record = {
                String.valueOf(card.getCardId()),
                String.valueOf(card.getUserId()),
                card.getCardholderName(),
                card.getCardNumberLast4(),
                card.getCardType(),
                String.valueOf(card.getExpiryMonth()),
                String.valueOf(card.getExpiryYear()),
                String.valueOf(card.getAddedOn() != null ? card.getAddedOn().getTime() : System.currentTimeMillis()),
                String.valueOf(card.isDefaultCard())
        };
        return FileDatabase.updateRecord(FILE_NAME, String.valueOf(card.getCardId()), record);
    }

    // Get All Cards by User ID
    public List<PaymentCard> getCardsByUserId(int userId) {
        List<PaymentCard> cards = new ArrayList<>();
        List<String[]> records = FileDatabase.readAll(FILE_NAME);
        for (String[] record : records) {
            if (Integer.parseInt(record[1]) == userId) {
                cards.add(mapToPaymentCard(record));
            }
        }
        return cards;
    }

    // Get Card by ID
    public PaymentCard getCardById(int cardId) {
        List<String[]> records = FileDatabase.readAll(FILE_NAME);
        for (String[] record : records) {
            if (Integer.parseInt(record[0]) == cardId) {
                return mapToPaymentCard(record);
            }
        }
        return null;
    }

    // Delete Card
    public boolean deleteCard(int cardId) {
        return FileDatabase.deleteRecord(FILE_NAME, String.valueOf(cardId));
    }

    // Set Default Card (Only one default per user)
    public boolean setDefaultCard(int userId, int cardId) {
        List<PaymentCard> userCards = getCardsByUserId(userId);
        for (PaymentCard card : userCards) {
            card.setDefaultCard(card.getCardId() == cardId);
            updatePaymentCard(card);
        }
        return true;
    }

    // Helper Method: Map record to PaymentCard
    private PaymentCard mapToPaymentCard(String[] record) {
        PaymentCard card = new PaymentCard();
        card.setCardId(Integer.parseInt(record[0]));
        card.setUserId(Integer.parseInt(record[1]));
        card.setCardholderName(record[2]);
        card.setCardNumberLast4(record[3]);
        card.setCardType(record[4]);
        card.setExpiryMonth(Integer.parseInt(record[5]));
        card.setExpiryYear(Integer.parseInt(record[6]));
        card.setAddedOn(new Timestamp(Long.parseLong(record[7])));
        card.setDefaultCard(Boolean.parseBoolean(record[8]));
        return card;
    }
}

