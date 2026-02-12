package com.wipro.bus.servlets;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.List;

import com.wipro.bus.bean.BusBookingBean;
import com.wipro.bus.service.Administrator;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    Administrator admin = new Administrator();

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String operation = request.getParameter("operation");

        if (operation == null) {
            response.sendRedirect("error.html");
            return;
        }

        // 1️⃣ Add Record
        if (operation.equals("newRecord")) {

            try {
                BusBookingBean bean = new BusBookingBean();

                bean.setPassengerName(request.getParameter("passengerName"));
                bean.setBusNumber(request.getParameter("busNumber"));

                SimpleDateFormat sdf =
                        new SimpleDateFormat("yyyy-MM-dd");

                bean.setTravelDate(
                        sdf.parse(request.getParameter("travelDate")));

                bean.setSeatNo(request.getParameter("seatNo"));
                bean.setTicketNo(request.getParameter("ticketNo"));
                bean.setRemarks(request.getParameter("remarks"));

                String result = admin.addRecord(bean);

                if (result.equals("FAIL") ||
                    result.equals("INVALID INPUT") ||
                    result.equals("INVALID PASSENGER NAME") ||
                    result.equals("ALREADY EXISTS")) {

                    response.sendRedirect("error.html");
                } else {
                    response.sendRedirect("success.html");
                }

            } catch (Exception e) {
                response.sendRedirect("error.html");
            }
        }

        // 2️⃣ View Single Record
        else if (operation.equals("viewRecord")) {

            try {
                SimpleDateFormat sdf =
                        new SimpleDateFormat("yyyy-MM-dd");

                BusBookingBean bean =
                        admin.viewRecord(
                                request.getParameter("passengerName"),
                                sdf.parse(request.getParameter("travelDate")));

                if (bean == null) {
                    request.setAttribute("message",
                            "No matching records exists! Please try again!");
                } else {
                    request.setAttribute("bean", bean);
                }

                RequestDispatcher rd =
                        request.getRequestDispatcher("displayBusBooking.jsp");
                rd.forward(request, response);

            } catch (Exception e) {
                response.sendRedirect("error.html");
            }
        }

        // 3️⃣ View All Records
        else if (operation.equals("viewAllRecords")) {

            List<BusBookingBean> list =
                    admin.viewAllRecords();

            if (list == null || list.isEmpty()) {
                request.setAttribute("message",
                        "No records available!");
            } else {
                request.setAttribute("list", list);
            }

            RequestDispatcher rd =
                    request.getRequestDispatcher("displayAllBusBookings.jsp");
            rd.forward(request, response);
        }
    }
}

