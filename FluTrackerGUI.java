package edu.sdmesa.cisc191;
import javax.swing.JFrame;

import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.Font;
import java.io.IOException;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import java.util.ArrayList;

/**
  * Lead Author(s):
 * @author Noel Mathew
 * Resources:
 * https://docs.oracle.com/javase/tutorial/uiswing/painting/
 * https://docs.oracle.com/en/java/javase/25/docs/api/java.desktop/java/awt/Graphics2D.html
 * https://docs.oracle.com/javase/tutorial/2d/basic2d/?
 * https://www.youtube.com/watch?v=9wAOe62KBtM
 * https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/time/format/DateTimeFormatter.html?
 * ChatGPT link: https://chatgpt.com/c/6b1ef0bf-c510-83e8-874a-2f5ee0ed50d4
 *Date:
 *11/11/2026
 * Responsibilities of class:
 * - Create the main menu for the Flu Case Tracking Application.
 * - Display buttons for the main features.
 * Other Contributers
 * Dad(Helped me with some of the coding especially for the date validation)
 */
public class FluTrackerGUI extends JFrame 
{
	private CaseManager manager;
	 public FluTrackerGUI()
	    {
		  // Connect CaseManager to CSVDataStorage
		    DataStorage storage = new CSVDataStorage("flu_cases.csv");
		    manager = new CaseManager(storage);

		    // Load existing flu cases
		    try
		    {
		        manager.loadCases();
		        System.out.println("Cases loaded: " + manager.getAllCases().size());
		    }
		    catch (IOException e)
		    {
		        System.out.println("Error loading cases: " + e.getMessage());
		    }
		   // Set up the window
	        setTitle("Flu Case Tracker");
	        setSize(500, 400);
	        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	        setLocationRelativeTo(null);

	        // Create the title
	        JLabel title = new JLabel(
	            "<html><center>Main Menu<br>"
	            + "Flu Case Tracker<br>"
	            + "San Diego, California</center></html>",
	            SwingConstants.CENTER
	        );

	        title.setFont(new Font("Arial", Font.BOLD, 20));

	        // Create the four buttons
	        //creates add case
	        JButton addButton = new JButton("Add Case");
	        addButton.addActionListener(e -> showAddCaseForm());
	      //creates view case
	        JButton viewButton = new JButton("View Cases");
	        viewButton.addActionListener(e -> showViewCases());
	      //creates search case
	        JButton searchButton = new JButton("Search Cases");
	        searchButton.addActionListener(e -> showSearchCases());
	        JButton statisticsButton = new JButton("Statistics");
	        statisticsButton.addActionListener(e -> showStatistics());

	        // Create a panel with 2 rows and 2 columns
	        JPanel buttonPanel = new JPanel();
	        buttonPanel.setLayout(new GridLayout(2, 2, 20, 20));

	        buttonPanel.add(addButton);
	        buttonPanel.add(viewButton);
	        buttonPanel.add(searchButton);
	        buttonPanel.add(statisticsButton);

	        // Organize the window
	        setLayout(new BorderLayout(20, 20));

	        add(title, BorderLayout.NORTH);
	        add(buttonPanel, BorderLayout.CENTER);

	        // Display the GUI
	        setVisible(true);
	    }
	 private void showAddCaseForm()
	 {
	     JTextField idField = new JTextField();
	     JTextField nameField = new JTextField();
	     JTextField dateField = new JTextField();
	     //Creates a drop down menu
	     JComboBox<String> typeField = new JComboBox<>(
	    		    new String[]{"Influenza A", "Influenza B"}
	    		);
	     
	    //Creates a drop down menu
	    JComboBox<String> severityField = new JComboBox<>(
	    		    new String[]{"Mild", "Moderate", "Severe"}
	    		);
	     JTextField zipField = new JTextField();

	     JPanel form = new JPanel(new GridLayout(6, 2, 10, 10));

	     form.add(new JLabel("Case ID:"));
	     form.add(idField);

	     form.add(new JLabel("Patient Name:"));
	     form.add(nameField);

	     form.add(new JLabel("Date Reported (YYYY-MM-DD):"));
	     form.add(dateField);

	     form.add(new JLabel("Flu Type:"));
	     form.add(typeField);

	     form.add(new JLabel("Severity:"));
	     form.add(severityField);

	     form.add(new JLabel("ZIP Code:"));
	     form.add(zipField);

	     int result = JOptionPane.showConfirmDialog(
	         this,
	         form,
	         "Add New Flu Case",
	         JOptionPane.OK_CANCEL_OPTION
	     );

	     if (result == JOptionPane.OK_OPTION)
	     {
	         try
	         {
	             // Get information from the form
	             int caseId = Integer.parseInt(idField.getText().trim());
	             String patientName = nameField.getText().trim();
	             String date = dateField.getText().trim();

	             String fluType = (String) typeField.getSelectedItem();
	             String severity = (String) severityField.getSelectedItem();

	             String zipCode = zipField.getText().trim();

	             // Check for missing information
	             if (patientName.isEmpty() || date.isEmpty() || zipCode.isEmpty())
	             {
	                 JOptionPane.showMessageDialog(
	                     this,
	                     "Please fill in all fields.",
	                     "Input Error",
	                     JOptionPane.ERROR_MESSAGE
	                 );
	                 return;
	             }

	             // Check that the date is valid
	             DateTimeFormatter formatter = DateTimeFormatter
	                 .ofPattern("uuuu-MM-dd")
	                 .withResolverStyle(ResolverStyle.STRICT);

	             LocalDate.parse(date, formatter);

	             // Check for duplicate case IDs
	             if (manager.searchById(caseId) != null)
	             {
	                 JOptionPane.showMessageDialog(
	                     this,
	                     "A case with this ID already exists.",
	                     "Duplicate Case",
	                     JOptionPane.ERROR_MESSAGE
	                 );
	                 return;
	             }

	             // Create a new flu case
	             FluCase newCase = new FluCase(
	                 caseId,
	                 patientName,
	                 date,
	                 fluType,
	                 severity,
	                 zipCode
	             );

	             // Add and save the case
	             manager.addCase(newCase);
	             manager.saveCases();

	             JOptionPane.showMessageDialog(
	                 this,
	                 "Flu case saved successfully!"
	             );
	         }
	         catch (NumberFormatException e)
	         {
	             JOptionPane.showMessageDialog(
	                 this,
	                 "Case ID must be a whole number.",
	                 "Input Error",
	                 JOptionPane.ERROR_MESSAGE
	             );
	         }
	         catch (DateTimeParseException e)
	         {
	             JOptionPane.showMessageDialog(
	                 this,
	                 "Invalid date! Please use YYYY-MM-DD.\n"
	                 + "Example: 2026-12-01",
	                 "Date Error",
	                 JOptionPane.ERROR_MESSAGE
	             );
	         }
	         catch (IOException e)
	         {
	             JOptionPane.showMessageDialog(
	                 this,
	                 "Error saving case: " + e.getMessage(),
	                 "File Error",
	                 JOptionPane.ERROR_MESSAGE
	             );
	         }
	     }
	 }
	 private void showViewCases()
	 {
	     String[] columns = {
	         "Case ID", "Patient Name", "Date",
	         "Flu Type", "Severity", "ZIP Code"
	     };

	     java.util.ArrayList<FluCase> cases = manager.getAllCases();

	     String[][] data = new String[cases.size()][6];

	     for (int i = 0; i < cases.size(); i++)
	     {
	         FluCase fluCase = cases.get(i);

	         data[i][0] = String.valueOf(fluCase.getCaseId());
	         data[i][1] = fluCase.getPatientName();
	         data[i][2] = fluCase.getDateReported();
	         data[i][3] = fluCase.getFluType();
	         data[i][4] = fluCase.getSeverity();
	         data[i][5] = fluCase.getZipCode();
	     }

	     JTable table = new JTable(data, columns);
	     table.setEnabled(false);

	     JScrollPane scrollPane = new JScrollPane(table);
	     scrollPane.setPreferredSize(new java.awt.Dimension(750, 300));

	     JOptionPane.showMessageDialog(
	         this,
	         scrollPane,
	         "All Flu Cases",
	         JOptionPane.PLAIN_MESSAGE
	     );
	 }
	 private void showSearchCases()
	 {
	     // Let the user choose how to search
	     String[] options = {"Case ID", "Patient Name"};

	     JComboBox<String> searchType = new JComboBox<>(options);
	     JTextField searchField = new JTextField();

	     JPanel form = new JPanel(new GridLayout(2, 2, 10, 10));

	     form.add(new JLabel("Search By:"));
	     form.add(searchType);

	     form.add(new JLabel("Enter Search Value:"));
	     form.add(searchField);

	     int result = JOptionPane.showConfirmDialog(
	         this,
	         form,
	         "Search Flu Cases",
	         JOptionPane.OK_CANCEL_OPTION
	     );

	     if (result != JOptionPane.OK_OPTION)
	     {
	         return;
	     }

	     String input = searchField.getText().trim();
	     String selectedType = (String) searchType.getSelectedItem();

	     if (input.isEmpty())
	     {
	         JOptionPane.showMessageDialog(
	             this,
	             "Please enter a search value.",
	             "Input Error",
	             JOptionPane.ERROR_MESSAGE
	         );
	         return;
	     }

	     if (selectedType.equals("Case ID"))
	     {
	         try
	         {
	             int caseId = Integer.parseInt(input);

	             FluCase foundCase = manager.searchById(caseId);

	             if (foundCase != null)
	             {
	                 JOptionPane.showMessageDialog(
	                     this,
	                     foundCase.toString(),
	                     "Case Found",
	                     JOptionPane.INFORMATION_MESSAGE
	                 );
	             }
	             else
	             {
	                 JOptionPane.showMessageDialog(
	                     this,
	                     "No case found with ID: " + caseId,
	                     "Case Not Found",
	                     JOptionPane.WARNING_MESSAGE
	                 );
	             }
	         }
	         catch (NumberFormatException e)
	         {
	             JOptionPane.showMessageDialog(
	                 this,
	                 "Case ID must be a whole number.",
	                 "Input Error",
	                 JOptionPane.ERROR_MESSAGE
	             );
	         }
	     }
	     else if (selectedType.equals("Patient Name"))
	     {
	    	// Search for cases by patient name
	    	    ArrayList<FluCase> foundCases = manager.searchByName(input);

	    	    if (!foundCases.isEmpty())
	    	    {
	    	        StringBuilder results = new StringBuilder();

	    	        for (FluCase fluCase : foundCases)
	    	        {
	    	            results.append(fluCase.toString());
	    	            results.append("\n\n");
	    	        }

	    	        JOptionPane.showMessageDialog(
	    	            this,
	    	            results.toString(),
	    	            "Cases Found",
	    	            JOptionPane.INFORMATION_MESSAGE
	    	        );
	    	    }
	    	    else
	    	    {
	    	        JOptionPane.showMessageDialog(
	    	            this,
	    	            "No cases found with patient name: " + input,
	    	            "Case Not Found",
	    	            JOptionPane.WARNING_MESSAGE
	    	        );
	    	    }
	     }
	 }
	 private void showStatistics()
	 {
	     Statistics stats = new Statistics(manager.getAllCases());

	     // Get total cases
	     int totalCases = stats.getTotalCases();

	     // Get flu severity statistics
	     String[] severityLabels = {"Mild", "Moderate", "Severe"};

	     int[] severityValues = {
	         stats.countBySeverity("Mild"),
	         stats.countBySeverity("Moderate"),
	         stats.countBySeverity("Severe")
	     };

	     // Get influenza type statistics
	     String[] fluLabels = {"Influenza A", "Influenza B"};

	     int[] fluValues = {
	         stats.countByFluType("Influenza A"),
	         stats.countByFluType("Influenza B")
	     };

	     // Collect all dates in chronological order
	     java.util.TreeSet<String> dates = new java.util.TreeSet<>();

	     for (FluCase fluCase : manager.getAllCases())
	     {
	         dates.add(fluCase.getDateReported());
	     }

	     String[] dateLabels = dates.toArray(new String[0]);
	     int[] dateValues = new int[dateLabels.length];

	     // Count how many flu cases were reported on each date
	     for (int i = 0; i < dateLabels.length; i++)
	     {
	         dateValues[i] = stats.countByDate(dateLabels[i]);
	     }

	     // Create a new statistics window
	     JFrame graphFrame = new JFrame("Flu Case Statistics");

	     graphFrame.setSize(900, 750);
	     graphFrame.setLocationRelativeTo(this);
	     graphFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

	     // Create main panel
	     JPanel mainPanel = new JPanel();
	     mainPanel.setLayout(new javax.swing.BoxLayout(
	         mainPanel, javax.swing.BoxLayout.Y_AXIS
	     ));

	     // Display total number of cases
	     JLabel totalLabel = new JLabel(
	         "Total Flu Cases: " + totalCases,
	         SwingConstants.CENTER
	     );

	     totalLabel.setFont(new Font("Arial", Font.BOLD, 24));
	     totalLabel.setAlignmentX(java.awt.Component.CENTER_ALIGNMENT);

	     mainPanel.add(totalLabel);

	     // Create the severity bar graph
	     StatisticsGraphPanel severityGraph = new StatisticsGraphPanel(
	         "Flu Cases by Severity",
	         severityLabels,
	         severityValues,
	         false
	     );

	     mainPanel.add(severityGraph);

	     // Create the influenza type bar graph
	     StatisticsGraphPanel fluGraph = new StatisticsGraphPanel(
	         "Flu Cases by Influenza Type",
	         fluLabels,
	         fluValues,
	         false
	     );

	     mainPanel.add(fluGraph);

	     // Create the date line graph
	     StatisticsGraphPanel dateGraph = new StatisticsGraphPanel(
	         "Flu Cases Reported Over Time",
	         dateLabels,
	         dateValues,
	         true
	     );

	     mainPanel.add(dateGraph);

	     // Add scrolling 
	     JScrollPane scrollPane = new JScrollPane(mainPanel);

	     graphFrame.add(scrollPane);
	     graphFrame.setVisible(true);
	 }

	    public static void main(String[] args)
	    {
	        javax.swing.SwingUtilities.invokeLater(() -> {
	            new FluTrackerGUI();
	        });
	    
	    }

}

