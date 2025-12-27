package com.khas.lesson12;

import javax.sound.midi.*;
import javax.swing.*;
import java.awt.*;

public class MiniMusicPlayer3 {
    static JFrame frame = new JFrame();
    static MyDrawPanel5 myDrawPanel5;

    public static void main(String[] args) {
        MiniMusicPlayer3 miniMusicPlayer3 = new MiniMusicPlayer3();
        miniMusicPlayer3.go();
    }

    public void setUpGui() {
        myDrawPanel5 = new MyDrawPanel5();
        frame.getContentPane().add(myDrawPanel5);
        frame.setBounds(30, 30, 300, 300);
        frame.setVisible(true);
    }

    public void go() {
        setUpGui();

        try {
            Sequencer sequencer = MidiSystem.getSequencer();
            sequencer.open();
            sequencer.addControllerEventListener(myDrawPanel5, new int[]{127});
            Sequence sequence = new Sequence(Sequence.PPQ, 4);
            Track track = sequence.createTrack();

            int r = 0;
            for (int i = 0; i < 61; i+= 4) {
                track.add(midiEvent(144, 1, r, 100, i));
                track.add(midiEvent(176, 1, 127, 0, i));
                track.add(midiEvent(128, 1, r, 100, i +2));
            }
            sequencer.setSequence(sequence);
            sequencer.start();
            sequencer.setTempoInBPM(220);
        } catch (Exception e) {

        }
    }

    public MidiEvent midiEvent(int comd, int ch, int one, int two, int tick) {
        MidiEvent event = null;
        try {
            ShortMessage a = new ShortMessage();
            a.setMessage(comd, ch, one, two);
            event = new MidiEvent(a, tick);
        } catch (Exception e) {}
        return event;
    }

    class MyDrawPanel5 extends JPanel implements ControllerEventListener {
        boolean msg = false;
        @Override
        public void controlChange(ShortMessage event) {
            msg = true;
            repaint();
        }

        public void paintComponent(Graphics g) {
            if (msg) {
                Graphics2D g2 = (Graphics2D) g;
                int red = (int) (Math.random() * 250);
                int blue = (int) (Math.random() * 250);
                int green = (int) (Math.random() * 250);

                g2.setColor(new Color(red, blue, green));

                int ht = (int) ((Math.random() * 120) + 10);
                int width = (int) ((Math.random() * 120) + 10);
                int x = (int) ((Math.random() * 40) + 10);
                int y = (int) ((Math.random() * 40) + 10);
                g2.fillRect(x,y,ht,width);
                msg = false;
            }



        }
    }
}
