package com.examly;

import com.examly.entity.*;
import com.examly.exception.ComplaintNotFoundException;
import com.examly.exception.CustomerAlreadyExistsException;
import com.examly.service.*;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class MainModule {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        CustomerDAO customerDAO = new CustomerDAOImpl();
        AgentDAO agentDAO = new AgentDAOImpl();
        DepartmentDAO departmentDAO = new DepartmentDAOImpl();
        ComplaintDAO complaintDAO = new ComplaintDAOImpl();
        ResolutionDAO resolutionDAO = new ResolutionDAOImpl();
        FeedbackDAO feedbackDAO = new FeedbackDAOImpl();

        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

        while (true) {
            System.out.println("\n=== Complaint Management System ===");
            System.out.println("Choose an option:");
            System.out.println("1. Register Customer");
            System.out.println("2. Add Agent");
            System.out.println("3. Add Department");
            System.out.println("4. File Complaint");
            System.out.println("5. View All Complaints");
            System.out.println("6. View Complaints by Customer");
            System.out.println("7. Update Complaint Status");
            System.out.println("8. Add Resolution");
            System.out.println("9. View Resolutions by Complaint");
            System.out.println("10. Add Feedback");
            System.out.println("11. View All Agents");
            System.out.println("12. View All Departments");
            System.out.println("13. Exit");
            System.out.print("Enter choice: ");

            int choice = -1;
            try {
                if (scanner.hasNextInt()) {
                    choice = scanner.nextInt();
                } else {
                    scanner.next(); 
                    continue;
                }
            } catch (Exception e) {
                continue;
            }

            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Name: ");
                    String custName = scanner.nextLine();
                    System.out.print("Email: ");
                    String custEmail = scanner.nextLine();
                    System.out.print("Phone Number: ");
                    String custPhone = scanner.nextLine();
                    System.out.print("Address: ");
                    String custAddress = scanner.nextLine();
                    System.out.print("Customer Type (Individual/Corporate/Government): ");
                    String custType = scanner.nextLine();
                    Customer customer = new Customer(custName, custEmail, custPhone, custAddress, custType);
                    try {
                        if (customerDAO.addCustomer(customer)) {
                            System.out.println("Customer registered successfully.");
                        }
                    } catch (CustomerAlreadyExistsException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 2:
                    System.out.print("Name: ");
                    String agentName = scanner.nextLine();
                    System.out.print("Email: ");
                    String agentEmail = scanner.nextLine();
                    System.out.print("Phone Number: ");
                    String agentPhone = scanner.nextLine();
                    System.out.print("Department: ");
                    String agentDept = scanner.nextLine();
                    System.out.print("Specialization: ");
                    String agentSpec = scanner.nextLine();
                    Agent agent = new Agent(agentName, agentEmail, agentPhone, agentDept, agentSpec);
                    if (agentDAO.addAgent(agent)) {
                        System.out.println("Agent added successfully.");
                    }
                    break;
                case 3:
                    System.out.print("Department Name: ");
                    String deptName = scanner.nextLine();
                    System.out.print("Description: ");
                    String deptDesc = scanner.nextLine();
                    System.out.print("Head Name: ");
                    String deptHead = scanner.nextLine();
                    System.out.print("Contact Email: ");
                    String deptEmail = scanner.nextLine();
                    Department department = new Department(deptName, deptDesc, deptHead, deptEmail);
                    if (departmentDAO.addDepartment(department)) {
                        System.out.println("Department added successfully.");
                    }
                    break;
                case 4:
                    System.out.print("Customer ID: ");
                    int compCustId = Integer.parseInt(scanner.nextLine());
                    System.out.print("Department ID: ");
                    int compDeptId = Integer.parseInt(scanner.nextLine());
                    System.out.print("Title: ");
                    String compTitle = scanner.nextLine();
                    System.out.print("Description: ");
                    String compDesc = scanner.nextLine();
                    System.out.print("Priority (Low/Medium/High/Critical): ");
                    String compPriority = scanner.nextLine();
                    Complaint complaint = new Complaint(compCustId, compDeptId, compTitle, compDesc, compPriority, "Open", new Date());
                    if (complaintDAO.addComplaint(complaint)) {
                        System.out.println("Complaint filed successfully.");
                    }
                    break;
                case 5:
                    List<Complaint> complaints = complaintDAO.getAllComplaints();
                    System.out.println("--- All Complaints ---");
                    for (Complaint c : complaints) {
                        System.out.println(c.getComplaintId() + ". " + c.getTitle() + " | Priority: " + c.getPriority() + " | Status: " + c.getStatus() + " | Filed: " + dateFormat.format(c.getFiledDate()));
                    }
                    break;
                case 6:
                    System.out.print("Customer ID: ");
                    int searchCustId = Integer.parseInt(scanner.nextLine());
                    List<Complaint> customerComplaints = complaintDAO.getComplaintsByCustomer(searchCustId);
                    System.out.println("--- Complaints for Customer " + searchCustId + " ---");
                    for (Complaint c : customerComplaints) {
                        System.out.println(c.getComplaintId() + ". " + c.getTitle() + " | Priority: " + c.getPriority() + " | Status: " + c.getStatus());
                    }
                    break;
                case 7:
                    System.out.print("Complaint ID: ");
                    int updateCompId = Integer.parseInt(scanner.nextLine());
                    System.out.print("New Status (Open/In Progress/Resolved/Closed): ");
                    String newStatus = scanner.nextLine();
                    try {
                        if (complaintDAO.updateComplaintStatus(updateCompId, newStatus)) {
                            System.out.println("Complaint status updated successfully.");
                        }
                    } catch (ComplaintNotFoundException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 8:
                    System.out.print("Complaint ID: ");
                    int resCompId = Integer.parseInt(scanner.nextLine());
                    System.out.print("Agent ID: ");
                    int resAgentId = Integer.parseInt(scanner.nextLine());
                    System.out.print("Resolution Details: ");
                    String resDetails = scanner.nextLine();
                    System.out.print("Resolution Status (Partial/Full): ");
                    String resStatus = scanner.nextLine();
                    Resolution resolution = new Resolution(resCompId, resAgentId, resDetails, new Date(), resStatus);
                    if (resolutionDAO.addResolution(resolution)) {
                        try {
                            complaintDAO.updateComplaintStatus(resCompId, "Resolved");
                            System.out.println("Resolution added successfully. Complaint status updated to Resolved.");
                        } catch (ComplaintNotFoundException e) {
                            System.out.println("Resolution added successfully.");
                        }
                    }
                    break;
                case 9:
                    System.out.print("Complaint ID: ");
                    int queryCompId = Integer.parseInt(scanner.nextLine());
                    List<Resolution> resolutions = resolutionDAO.getResolutionsByComplaint(queryCompId);
                    System.out.println("--- Resolutions for Complaint " + queryCompId + " ---");
                    for (Resolution r : resolutions) {
                        System.out.println(r.getResolutionId() + ". Agent ID: " + r.getAgentId() + " | Status: " + r.getResolutionStatus() + " | Date: " + dateFormat.format(r.getResolvedDate()) + " | Details: " + r.getResolutionDetails());
                    }
                    break;
                case 10:
                    System.out.print("Complaint ID: ");
                    int feedCompId = Integer.parseInt(scanner.nextLine());
                    System.out.print("Customer ID: ");
                    int feedCustId = Integer.parseInt(scanner.nextLine());
                    System.out.print("Rating (1-5): ");
                    int feedRating = Integer.parseInt(scanner.nextLine());
                    System.out.print("Comments: ");
                    String feedComments = scanner.nextLine();
                    Feedback feedback = new Feedback(feedCompId, feedCustId, feedRating, feedComments, new Date());
                    if (feedbackDAO.addFeedback(feedback)) {
                        System.out.println("Feedback submitted successfully.");
                    }
                    break;
                case 11:
                    List<Agent> agents = agentDAO.getAllAgents();
                    System.out.println("--- Agents ---");
                    for (Agent a : agents) {
                        System.out.println(a.getAgentId() + ". " + a.getName() + " | Department: " + a.getDepartment() + " | Specialization: " + a.getSpecialization());
                    }
                    break;
                case 12:
                    List<Department> departments = departmentDAO.getAllDepartments();
                    System.out.println("--- Departments ---");
                    for (Department d : departments) {
                        System.out.println(d.getDepartmentId() + ". " + d.getName() + " | Head: " + d.getHeadName() + " | Contact: " + d.getContactEmail());
                    }
                    break;
                case 13:
                    System.out.println("Exiting. Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
}
