package com.medsphere.model;
import java.io.Serializable;
import java.util.*;
public class Hospital implements Serializable {
 private static final long serialVersionUID=1L;
 public final Map<String,List<Map<String,String>>> tables=new LinkedHashMap<>();
 public Hospital(){for(String t:List.of("patients","doctors","appointments","beds","medicines","bills","records","emergencies","notifications")) tables.put(t,new ArrayList<>());}
}
