import javax.swing.*;
//My swing app
public class p01{
    public static void main(String[] args){
        // Create the frame(window)
        JFrame frame = new JFrame("My First Swing App");//window title
        frame.setSize(600,400); // set form size in px(pixel)
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Close on exit

        // Create a panel to hold UI components
        JPanel panel = new JPanel();
        frame.add(panel);
        placeComponents(panel);

        // set the frame visibility
        frame.setVisible(true);
    }

        private static void placeComponents(JPanel panel){
        //set layout manager (default: FlowLayout)
        panel.setLayout(null); // Absolute positioning






            // (Number 1 label & textbox)
        //Add lable 
        JLabel userLabel = new JLabel("Number 01 :-");
        userLabel.setBounds(10, 20, 80, 25); // X, Y, Width, height
        panel.add(userLabel); // create label add to window

        //add a text field 01
        JTextField userText = new JTextField(20);
        userText.setBounds(100, 20, 165, 25);
        panel.add(userText); // create text field (text box) add to window







             // (Number 2 label & textbox)
        //Add lable1 
        JLabel userLabel1 = new JLabel("Number 02 :-");
        userLabel1.setBounds(10, 60, 80, 25); // X, Y, Width, height
        panel.add(userLabel1); // create label add to window

        //add a text field 01
        JTextField userText1 = new JTextField(20);
        userText1.setBounds(100, 60, 165, 25);
        panel.add(userText1); // create text field (text box) add to window






        /*

        // (Number 3 label & textbox)
         //Add lable2 
        JLabel userLabel2 = new JLabel("Grade :-");
        userLabel2.setBounds(10, 100, 80, 25); // X, Y, Width, height
        panel.add(userLabel2); // create label add to window

        //add a text field 01
        JTextField userText2 = new JTextField(20);
        userText2.setBounds(100, 100, 165, 25);
        panel.add(userText2); // create text field (text box) add to window






        // (Number 4 label & textbox)
        //Add lable3 
        JLabel userLabel3 = new JLabel("Class :-");
        userLabel3.setBounds(10, 140, 80, 25); // X, Y, Width, height
        panel.add(userLabel3); // create label add to window

        //add a text field 01
        JTextField userText3 = new JTextField(20);
        userText3.setBounds(100, 140, 165, 25);
        panel.add(userText3); // create text field (text box) add to window


        */





       
            // (2 login bttn)

        // Add a button
        JButton AddBtn = new JButton("+");
        AddBtn.setBounds(100, 180, 80, 25);
        panel.add(AddBtn); // Create button add in to windo

        
        // add an action listener to the button
        AddBtn.addActionListener(e -> {
            int num1 = Integer.parseInt(userText.getText());
            int num2 = Integer.parseInt(userText1.getText());

            int total = num1 + num2;

            String result = String.valueOf(total);
            JOptionPane.showMessageDialog(null, "Total : " + result);

        }); 







        
        // Add a button
        JButton AddBtn1 = new JButton("-");
        AddBtn1.setBounds(200, 180, 80, 25);
        panel.add(AddBtn1); // Create button add in to windo

        
        // add an action listener to the button
        AddBtn1.addActionListener(e -> {
            int num1 = Integer.parseInt(userText.getText());
            int num2 = Integer.parseInt(userText1.getText());

            int total = num1 - num2;

            String result = String.valueOf(total);
            JOptionPane.showMessageDialog(null, "Total : " + result);

        }); 









         // Add a button
        JButton AddBtn2 = new JButton("*");
        AddBtn2.setBounds(300, 180, 80, 25);
        panel.add(AddBtn2); // Create button add in to windo

        
        // add an action listener to the button
        AddBtn2.addActionListener(e -> {
            int num1 = Integer.parseInt(userText.getText());
            int num2 = Integer.parseInt(userText1.getText());

            int total = num1 * num2;

            String result = String.valueOf(total);
            JOptionPane.showMessageDialog(null, "Total : " + result);

        }); 






           // Add a button
        JButton AddBtn3 = new JButton("/");
        AddBtn3.setBounds(400, 180, 80, 25);
        panel.add(AddBtn3); // Create button add in to windo

        
        // add an action listener to the button
        AddBtn3.addActionListener(e -> {
            int num1 = Integer.parseInt(userText.getText());
            int num2 = Integer.parseInt(userText1.getText());

            int total = num1 / num2;

            String result = String.valueOf(total);
            JOptionPane.showMessageDialog(null, "Total : " + result);

        }); 




          // Add a button
        JButton AddBtn4 = new JButton("Del");
        AddBtn4.setBounds(500, 180, 80, 25);
        panel.add(AddBtn4); // Create button add in to windo

        
        // add an action listener to the button
        AddBtn4.addActionListener(e -> {
            int num1 = Integer.parseInt(userText.getText());
            int num2 = Integer.parseInt(userText1.getText());

            int total = num1 % num2;

            String result = String.valueOf(total);
            JOptionPane.showMessageDialog(null, "Total : " + result);

        }); 




        






    }
}