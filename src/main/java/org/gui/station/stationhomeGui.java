package org.gui.station;

import org.entity.Station;

import javax.swing.JFrame;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class stationhomeGui extends JFrame{
    private stationhome_mainpanel contentPane;
    stationhomeGui main;

    public stationhomeGui(Station station) {
        main = this;
        contentPane = new stationhome_mainpanel(main,station);
        getContentPane().add(contentPane);//
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(750, 600);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
