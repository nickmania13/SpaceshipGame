package Sounds;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import mainPacket.MainClass;

import java.net.URL;

public class GameAudio {
    private AudioInputStream audioInputStream;
    private Clip clip;

    public GameAudio() {
        loadSpaceAmbient();
    }

    public void loadSpaceAmbient() {
        try {
            URL resource = MainClass.class.getResource("../audio/space-ambience.wav");
            assert resource != null;
            audioInputStream = AudioSystem.getAudioInputStream(resource);
            clip = AudioSystem.getClip();
            clip.open(audioInputStream);
            clip.loop(Clip.LOOP_CONTINUOUSLY);

            FloatControl gainControl = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
            gainControl.setValue(-5.0f);

            clip.start();
        } catch (Exception ex) {
            System.out.println(ex);
        }
    }

    public void stop() {
        if (clip != null) {
            clip.stop();
            clip.close();
        }
    }
}
