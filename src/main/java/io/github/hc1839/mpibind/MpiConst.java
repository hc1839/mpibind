package io.github.hc1839.mpibind;

import com.sun.jna.Library;
import com.sun.jna.Native;
import com.sun.jna.Pointer;

public interface MpiConst extends Library {
  public static final MpiConst INSTANCE = (MpiConst) Native.load("mpiconst", MpiConst.class);

  public Pointer getMPI_BYTE();

  public Pointer getMPI_CHAR();

  public Pointer getMPI_COMM_WORLD();

  public Pointer getMPI_ERRCODES_IGNORE();

  public Pointer getMPI_INFO_NULL();

  public Pointer getMPI_STATUS_IGNORE();

  public Pointer getMPI_WCHAR();

  public long getSizeof_MPI_Comm();

  public long getSizeof_MPI_Group();

  public long getSizeof_MPI_Info();

  public long getSizeof_MPI_Request();

  public long getSizeof_MPI_Status();
}
