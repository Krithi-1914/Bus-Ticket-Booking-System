package com.wipro.bus.service;

import java.util.Date;
import java.util.List;

import com.wipro.bus.bean.BusBookingBean;
import com.wipro.bus.dao.BusBookingDAO;
import com.wipro.bus.util.InvalidInputException;

public class Administrator {

    BusBookingDAO dao = new BusBookingDAO();

    public String addRecord(BusBookingBean bean) {

        try {

            if (bean == null ||
                bean.getPassengerName() == null ||
                bean.getTravelDate() == null)
                throw new InvalidInputException();

            if (bean.getPassengerName().length() < 2)
                return "INVALID PASSENGER NAME";

            if (dao.recordExists(
                    bean.getPassengerName(),
                    bean.getTravelDate()))
                return "ALREADY EXISTS";

            String id =
                dao.generateRecordID(
                    bean.getPassengerName(),
                    bean.getTravelDate());

            bean.setRecordId(id);

            return dao.createRecord(bean);

        } catch (InvalidInputException e) {
            return "INVALID INPUT";
        }
    }

    public BusBookingBean viewRecord(String name, Date date) {
        return dao.fetchRecord(name, date);
    }

    public List<BusBookingBean> viewAllRecords() {
        return dao.fetchAllRecords();
    }
}
