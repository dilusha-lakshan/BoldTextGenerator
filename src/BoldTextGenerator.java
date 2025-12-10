import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
import java.awt.datatransfer.*;

public class BoldTextGenerator {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Bold Text Generator");
        frame.setSize(500, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        //Input Field
        JTextField inputField = new JTextField();
        inputField.setBounds(50, 20, 400, 30);
        frame.add(inputField);

        //Output Area
        JTextArea outputArea = new JTextArea();
        outputArea.setBounds(50, 100, 400, 100);
        outputArea.setLineWrap(true);
        outputArea.setWrapStyleWord(true);
        outputArea.setEditable(false);
        frame.add(outputArea);

        //Generate Button
        JButton generateButton = new JButton("Generate Bold Text");
        generateButton.setBounds(50, 60, 200, 30);
        frame.add(generateButton);

        //Copy Button
        JButton copyButton = new JButton("Copy");
        copyButton.setBounds(260, 60, 190, 30);
        frame.add(copyButton);

        //Action - Generate Bold Text
        generateButton.addActionListener(e -> {
            String input = inputField.getText();
            if(!input.isEmpty()) {
                outputArea.setText(toBold(input));
            }
        });

        //Action - Copy to Clipboard
        copyButton.addActionListener(e -> {
            StringSelection selection = new StringSelection(outputArea.getText());
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);
            JOptionPane.showMessageDialog(frame, "Copied to clipboard");
        });

        frame.setVisible(true);
    }

    //Bold Unicode
    public static String toBold(String text) {
        String[] boldUpper = {
                "𝐀","𝐁","𝐂","𝐃","𝐄","𝐅","𝐆","𝐇","𝐈","𝐉",
                "𝐊","𝐋","𝐌","𝐍","𝐎","𝐏","𝐐","𝐑","𝐒","𝐓",
                "𝐔","𝐕","𝐖","𝐗","𝐘","𝐙"
        };
        String[] boldLower = {
                "𝐚","𝐛","𝐜","𝐝","𝐞","𝐟","𝐠","𝐡","𝐢","𝐣",
                "𝐤","𝐥","𝐦","𝐧","𝐨","𝐩","𝐪","𝐫","𝐬","𝐭",
                "𝐮","𝐯","𝐰","𝐱","𝐲","𝐳"
        };

        StringBuilder bold = new StringBuilder();

        for(char c : text.toCharArray()) {
            if(c >= 'A' && c <= 'Z') bold.append(boldUpper[c - 'A']);
            else if(c >= 'a' && c <= 'z') bold.append(boldLower[c - 'a']);
            else bold.append(c);
        }

        return bold.toString();
    }


    //Bold Italic Placeholder (for future..)
    public static String toBoldItalic(String text) {
        return text; //we will implement later
    }

}
