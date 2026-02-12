package com.wipro.bus.dao;

import java.sql.*;
import java.util.Date;
import java.util.List;
import java.util.ArrayList;
import java.text.DateFormat;
import java.text.SimpleDateFormat;

import com.wipro.bus.bean.BusBookingBean;
import com.wipro.bus.util.DBUtil;

public class BusBookingDAO {

    public String createRecord(BusBookingBean bean) {

        try {
            Connection con = DBUtil.getDBConnection();

            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO BUSBOOK_TB VALUES(?,?,?,?,?,?,?)");

            ps.setString(1, bean.getRecordId());
            ps.setString(2, bean.getPassengerName());
            ps.setString(3, bean.getBusNumber());
            ps.setDate(4, new java.sql.Date(bean.getTravelDate().getTime()));
            ps.setString(5, bean.getSeatNo());
            ps.setString(6, bean.getTicketNo());
            ps.setString(7, bean.getRemarks());

            int result = ps.executeUpdate();

            if (result > 0)
                return bean.getRecordId();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return "FAIL";
    }

    public boolean recordExists(String passengerName, Date travelDate) {

        try {
            Connection con = DBUtil.getDBConnection();

            PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM BUSBOOK_TB WHERE PASSENGERNAME=? AND TRAVEL_DATE=?");

            ps.setString(1, passengerName);
            ps.setDate(2, new java.sql.Date(travelDate.getTime()));

            ResultSet rs = ps.executeQuery();

            if (rs.next())
                return true;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public String generateRecordID(String passengerName, Date travelDate) {

        String recordId = null;

        try {

            Connection con = DBUtil.getDBConnection();

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(
                    "SELECT BUSBOOK_SEQ.NEXTVAL FROM DUAL");

            rs.next();
            int seq = rs.getInt(1);

            DateFormat format =
                    new SimpleDateFormat("yyyyMMdd");

            String datePart = format.format(travelDate);

            String namePart =
                    passengerName.substring(0, 2).toUpperCase();

            if (seq < 10)
                recordId = datePart + namePart + "0" + seq;
            else
                recordId = datePart + namePart + seq;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return recordId;
    }

    public BusBookingBean fetchRecord(String passengerName, Date travelDate) {

        try {
            Connection con = DBUtil.getDBConnection();

            PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM BUSBOOK_TB WHERE PASSENGERNAME=? AND TRAVEL_DATE=?");

            ps.setString(1, passengerName);
            ps.setDate(2, new java.sql.Date(travelDate.getTime()));

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                BusBookingBean bean = new BusBookingBean();

                bean.setRecordId(rs.getString(1));
                bean.setPassengerName(rs.getString(2));
                bean.setBusNumber(rs.getString(3));
                bean.setTravelDate(rs.getDate(4));
                bean.setSeatNo(rs.getString(5));
                bean.setTicketNo(rs.getString(6));
                bean.setRemarks(rs.getString(7));

                return bean;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public List<BusBookingBean> fetchAllRecords() {

        List<BusBookingBean> list = new ArrayList<>();

        try {
            Connection con = DBUtil.getDBConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM BUSBOOK_TB");

            while (rs.next()) {

                BusBookingBean bean = new BusBookingBean();

                bean.setRecordId(rs.getString(1));
                bean.setPassengerName(rs.getString(2));
                bean.setBusNumber(rs.getString(3));
                bean.setTravelDate(rs.getDate(4));
                bean.setSeatNo(rs.getString(5));
                bean.setTicketNo(rs.getString(6));
                bean.setRemarks(rs.getString(7));

                list.add(bean);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
