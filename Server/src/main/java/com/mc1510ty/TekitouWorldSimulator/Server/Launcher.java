package com.mc1510ty.TekitouWorldSimulator.Server;

import com.mc1510ty.TekitouWorldSimulator.common.MemoryMonitor;

import java.util.Arrays;

public class Launcher {
    public static void main(String[] args) {
        if (Arrays.asList(args).contains("--memory-monitor")) {
            MemoryMonitor.launch("TekitouWorldSimulator Server");
        }
        new Main().start();
    }
}
