import com.pengrad.telegrambot.TelegramBot;
import com.pengrad.telegrambot.UpdatesListener;
import com.pengrad.telegrambot.model.Update;
import com.pengrad.telegrambot.model.request.ReplyKeyboardMarkup;
import com.pengrad.telegrambot.request.SendMessage;
import org.jetbrains.annotations.NotNull;
import service.FileService;
import service.TranslateService;

import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        TelegramBot telegramBot = new TelegramBot("BOT_TOKEN_HERE");
        Map<Long, String> userStates = new HashMap<>();
        telegramBot.setUpdatesListener(updates -> {
                    for (Update update : updates) {
                        if (update.message() != null && update.message().text() != null) {
                            long chatId = update.message().chat().id();
                            String userText = update.message().text();
                            if (userText.equals("/start")) {
                                ReplyKeyboardMarkup replyKeyboardMarkup = getReplyKeyboardMarkup();

                                telegramBot.execute(new SendMessage(chatId,
                                        "\uD83D\uDC4B Assalomu Aleykum! Siz uchbu bot orqali " +
                                                "so'zlarning tarjimasini bilib olishingiz va o'rganishingiz mumkin "
                                                + "bo'ladi!")
                                        .replyMarkup(replyKeyboardMarkup));
                            }
                            if (userText.equals("\uD83C\uDDEC\uD83C\uDDE7 ENG UZB \uD83C\uDDFA\uD83C\uDDFF")) {
                                userStates.put(chatId, userText);
                                telegramBot.execute(new SendMessage(chatId,
                                        "tarjima uchun ingliz tilidagi so'z yuboring : "));

                            } else if (userText.equals("\uD83C\uDDFA\uD83C\uDDFF UZB ENG \uD83C\uDDEC\uD83C\uDDE7")) {
                                userStates.put(chatId, userText);
                                telegramBot.execute(new SendMessage(chatId, "tarjima uchun o'zbek tilidagi so'z yuboring : "));
                            } else if (userText.equals("\uD83C\uDDF7\uD83C\uDDFA RUS UZB \uD83C\uDDFA\uD83C\uDDFF")) {
                                userStates.put(chatId, userText);
                                telegramBot.execute(new SendMessage(chatId, "tarjima uchun rus tilidagi so'z yuboring : "));
                            } else if (userText.equals("\uD83C\uDDFA\uD83C\uDDFF UZB RUS \uD83C\uDDF7\uD83C\uDDFA")) {
                                userStates.put(chatId, userText);
                                telegramBot.execute(new SendMessage(chatId, "tarjima uchun o'zbek tilidagi so'z yuboring : "));
                            }else {
                                String selectedMode = userStates.get(chatId);
                                if (selectedMode != null){
                                    String from = "";
                                    String to = "";
                                    if (selectedMode.equals("\uD83C\uDDEC\uD83C\uDDE7 ENG UZB \uD83C\uDDFA\uD83C\uDDFF")) {
                                        from = "en"; to = "uz";
                                    } else if (selectedMode.equals("\uD83C\uDDFA\uD83C\uDDFF UZB ENG \uD83C\uDDEC\uD83C\uDDE7")) {
                                        from = "uz"; to = "en";
                                    } else if (selectedMode.equals("\uD83C\uDDF7\uD83C\uDDFA RUS UZB \uD83C\uDDFA\uD83C\uDDFF")) {
                                        from = "ru"; to = "uz";
                                    } else if (selectedMode.equals("\uD83C\uDDFA\uD83C\uDDFF UZB RUS \uD83C\uDDF7\uD83C\uDDFA")) {
                                        from = "uz"; to = "ru";
                                    }
                                    TranslateService translateService = new TranslateService();
                                    String result = translateService.getTranslation(userText,from,to);
                                    telegramBot.execute(new  SendMessage(chatId,result));
                                    FileService fileService = new FileService();
                                    fileService.saveSearch(userText,result);
                                }
                            }
                        }
                    }
                    return UpdatesListener.CONFIRMED_UPDATES_ALL;
                }
        );
    }

    @NotNull
    private static ReplyKeyboardMarkup getReplyKeyboardMarkup() {
        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup(
                "\uD83C\uDDEC\uD83C\uDDE7 ENG UZB \uD83C\uDDFA\uD83C\uDDFF"
                , "\uD83C\uDDFA\uD83C\uDDFF UZB ENG \uD83C\uDDEC\uD83C\uDDE7"
        );
        replyKeyboardMarkup.addRow("\uD83C\uDDF7\uD83C\uDDFA RUS UZB \uD83C\uDDFA\uD83C\uDDFF"
                , "\uD83C\uDDFA\uD83C\uDDFF UZB RUS \uD83C\uDDF7\uD83C\uDDFA");
        replyKeyboardMarkup.resizeKeyboard(true);

        return replyKeyboardMarkup;
    }
}
