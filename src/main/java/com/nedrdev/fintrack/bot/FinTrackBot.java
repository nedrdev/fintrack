package com.nedrdev.fintrack.bot;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

@Component
public class FinTrackBot extends TelegramLongPollingBot {

    @Value("${telegram.allowed.chat.id}")
    private Long allowedChatId;
    
    public FinTrackBot(@Value("${telegram.bot.token}") String botToken) {
        super(botToken);
    }

    @Override
    public String getBotUsername() {
        return "fintrack_assist_bot";
    }

    @Override
    public void onUpdateReceived(Update update) {
        if (update.hasMessage() && update.getMessage().hasText()) {
            Long chatId = update.getMessage().getChatId();
            String textoRecebido = update.getMessage().getText();

            System.out.println("Mensagem recebida de Chat ID: " + chatId + " -> " + textoRecebido);

            SendMessage resposta = new SendMessage();
            resposta.setChatId(chatId.toString());
            resposta.setText("FinTrack online! O teu Chat ID é: " + chatId);

            try {
                execute(resposta);
            } catch (TelegramApiException e) {
                e.printStackTrace();
            }
        }
    }
}