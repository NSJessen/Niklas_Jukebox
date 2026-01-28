package com.example.jukebox;

import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;


public class Controller {

    @FXML private ListView<Song> songListView;
    @FXML private TextField titleField;
    @FXML private TextField artistField;
    @FXML private Label outputLabel;

    private final JukeboxModel model = new JukeboxModel();

    @FXML
    public void initialize(){
        songListView.setItems(model.getSongs());

        model.addSong(new Song("Lose Yourself", "Eminem"));
        model.addSong(new Song("California Love", "2Pac"));
        model.addSong(new Song("N.Y. State Of Mind", "Nas"));
        model.addSong(new Song("HUMBLE", "Kendrick Lamar"));
    }

    @FXML
    private void addSong(){
        String title = titleField.getText().trim();
        String artist = artistField.getText().trim();

        if (title.isEmpty() || artist.isEmpty()){
            outputLabel.setText("Skriv titel og kunstner");
            return;
        }

        model.addSong(new Song(title, artist));
        titleField.clear();
        artistField.clear();
        outputLabel.setText("");
    }

    @FXML
    private void removeSong(){
        Song selected = songListView.getSelectionModel().getSelectedItem();
        if (selected == null){
            outputLabel.setText("Du skal først vælge en sang");
            return;
        }

        model.removeSong(selected);
        outputLabel.setText("");
    }

    @FXML
    private void playSong(){
        Song selected = songListView.getSelectionModel().getSelectedItem();
        if (selected == null){
            outputLabel.setText("Du skal først vælge en sang");
            return;
        }

        outputLabel.setText("Spiller nu: " + selected);
    }

}
