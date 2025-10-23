package m7.lab.Command;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        RemoteControl remote = new RemoteControl();

        Light livingRoomLight = new Light("LivingRoomLight");
        Television livingRoomTV = new Television("LivingRoomTV");
        AirConditioner mainAC = new AirConditioner("MainAC");

        ICommand lightOn = new LightOnCommand(livingRoomLight);
        ICommand lightOff = new LightOffCommand(livingRoomLight);
        ICommand tvOn = new TVOnCommand(livingRoomTV);
        ICommand tvOff = new TVOffCommand(livingRoomTV);
        ICommand acOn = new ACOnCommand(mainAC);
        ICommand acOff = new ACOffCommand(mainAC);
        ICommand acEco = new SetACModeCommand(mainAC, "ECO");
        ICommand acComfort = new SetACModeCommand(mainAC, "COMFORT");

        remote.setCommands(lightOn, lightOff);
        System.out.println("=== Управление светом ===");
        remote.pressOnButton();
        remote.pressOffButton();
        remote.pressUndoButton();

        remote.setCommands(tvOn, tvOff);
        System.out.println("\n=== Управление телевизором ===");
        remote.pressOnButton();
        remote.pressOffButton();
        remote.pressUndoButton();

        remote.setCommands(acOn, acOff);
        System.out.println("\n=== Управление кондиционером ===");
        remote.pressOnButton();
        remote.pressOffButton();
        remote.pressUndoButton();

        ICommand movieMode = new MacroCommand(Arrays.asList(tvOn, acComfort, lightOff));
        ICommand awayMode = new MacroCommand(Arrays.asList(lightOff, tvOff, acOff));

        remote.setCommands(movieMode, awayMode);
        System.out.println("\n=== Movie Mode (MacroCommand) ===");
        remote.pressOnButton();
        System.out.println("\n--- Undo last (should undo movieMode) ---");
        remote.pressUndoButton();

        System.out.println("\n=== Away Mode (MacroCommand) ===");
        remote.pressOffButton();
        System.out.println("\n--- Undo last (should undo awayMode) ---");
        remote.pressUndoButton();

        remote.setCommands(null, null);
        System.out.println("\n=== No commands assigned ===");
        remote.pressOnButton();
        remote.pressOffButton();
        remote.pressUndoButton();

        System.out.println("\n=== Лог выполненных команд (последние " + remote.historySize() + ") ===");
        remote.printHistory();

        System.out.println("\n=== Установка режима кондиционера ECO через отдельную команду ===");
        remote.setCommands(acEco, acComfort);
        remote.pressOnButton();
        remote.pressUndoButton();
    }
}