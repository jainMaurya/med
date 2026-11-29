package com.medsphere.storage;
import com.medsphere.model.Hospital;
import java.io.*; import java.nio.file.*;
public class Storage {
 private final Path file;
 public Storage(Path dir) throws IOException {Files.createDirectories(dir);file=dir.resolve("hospital.ser");}
 public Hospital load() throws Exception {if(!Files.exists(file))return new Hospital();try(var in=new ObjectInputStream(Files.newInputStream(file))){in.setObjectInputFilter(ObjectInputFilter.Config.createFilter("maxdepth=30;maxrefs=200000;java.base/*;com.medsphere.model.Hospital;!*"));return (Hospital)in.readObject();}}
 public synchronized void save(Hospital h) throws IOException {Path tmp=file.resolveSibling("hospital.tmp");try(var out=new ObjectOutputStream(Files.newOutputStream(tmp))){out.writeObject(h);}try{Files.move(tmp,file,StandardCopyOption.REPLACE_EXISTING,StandardCopyOption.ATOMIC_MOVE);}catch(AtomicMoveNotSupportedException e){Files.move(tmp,file,StandardCopyOption.REPLACE_EXISTING);}}
 public synchronized void backup(Hospital h)throws IOException{save(h);Path dir=file.resolveSibling("backups");Files.createDirectories(dir);Files.copy(file,dir.resolve("hospital-"+System.currentTimeMillis()+".ser"));try(var files=Files.list(dir)){var list=files.sorted(java.util.Comparator.reverseOrder()).toList();for(int i=10;i<list.size();i++)Files.deleteIfExists(list.get(i));}}
}
