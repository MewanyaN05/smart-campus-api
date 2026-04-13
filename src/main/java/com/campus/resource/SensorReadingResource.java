package com.campus.resource;

import com.campus.DataStore;
import com.campus.exception.SensorUnavailableException;
import com.campus.model.Sensor;
import com.campus.model.SensorReading;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class SensorReadingResource {

    private String sensorId;
    private Map<String, Sensor> sensors = DataStore.getSensors();
    private Map<String, List<SensorReading>> readings = DataStore.getReadings();

    public SensorReadingResource(String sensorId) {
        this.sensorId = sensorId;
    }

    // GET all readings
    @GET
    public Response getReadings() {
        Sensor sensor = sensors.get(sensorId);
        if (sensor == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("{\"error\":\"Sensor not found\"}")
                    .build();
        }
        List<SensorReading> list = readings.getOrDefault(sensorId, new ArrayList<>());
        return Response.ok(list).build();
    }

    // POST new reading
    @POST
    public Response addReading(SensorReading reading) {
        Sensor sensor = sensors.get(sensorId);
        if (sensor == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("{\"error\":\"Sensor not found\"}")
                    .build();
        }
        // MAINTENANCE sensor check
        if ("MAINTENANCE".equalsIgnoreCase(sensor.getStatus())) {
            throw new SensorUnavailableException(
                "Sensor " + sensorId + " is under maintenance!");
        }
        // Reading save කරන්න
        readings.computeIfAbsent(sensorId, k -> new ArrayList<>()).add(reading);

        // Sensor currentValue update කරන්න
        sensor.setCurrentValue(reading.getValue());

        return Response.status(Response.Status.CREATED)
                .entity(reading)
                .build();
    }
}