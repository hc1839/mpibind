package io.github.hc1839.mpibind;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.IntBuffer;

import com.sun.jna.Library;
import com.sun.jna.Memory;
import com.sun.jna.Native;
import com.sun.jna.Pointer;

public interface Mpi extends Library {
  public static final Mpi INSTANCE = (Mpi) Native.load("mpi", Mpi.class);

  public int MPI_Comm_disconnect(Pointer comm);

  public int MPI_Comm_group(Pointer comm, Pointer group);

  public int MPI_Comm_rank(Pointer comm, IntBuffer rank);

  public int MPI_Comm_remote_group(Pointer comm, Pointer group);

  public int MPI_Comm_remote_size(Pointer comm, IntBuffer size);

  public int MPI_Comm_size(Pointer comm, IntBuffer size);

  public int MPI_Comm_spawn(
      String command,
      String[] argv,
      int maxprocs,
      Pointer info,
      int root,
      Pointer comm,
      Pointer intercomm,
      int[] array_of_errcodes);

  public int MPI_Get_count(Pointer status, Pointer datatype, IntBuffer count);

  public int MPI_Group_free(Pointer group);

  public int MPI_Group_size(Pointer group, IntBuffer size);

  public int MPI_Info_create(Pointer info);

  public int MPI_Info_get(
      Pointer info, String key, int valuelen, ByteBuffer value, IntBuffer flag);

  public int MPI_Info_get_valuelen(Pointer info, String key, IntBuffer valuelen, IntBuffer flag);

  public int MPI_Info_set(Pointer info, String key, String value);

  public int MPI_Init(IntBuffer argc, String[][] argv);

  public int MPI_Iprobe(int source, int tag, Pointer comm, IntBuffer flag, Pointer status);

  public int MPI_Irecv(
      Buffer buf, int count, Pointer datatype, int source, int tag, Pointer comm, Pointer request);

  public int MPI_Issend(
      Buffer buf, int count, Pointer datatype, int dest, int tag, Pointer comm, Pointer request);

  public int MPI_Finalize();

  public int MPI_Probe(int source, int tag, Pointer comm, Pointer status);

  public int MPI_Recv(
      Buffer buf, int count, Pointer datatype, int source, int tag, Pointer comm, Pointer status);

  public int MPI_Request_free(Pointer request);

  public int MPI_Ssend(Buffer buf, int count, Pointer datatype, int dest, int tag, Pointer comm);

  public int MPI_Wait(Pointer request, Pointer status);

  public int MPI_Waitall(int count, Pointer[] array_of_requests, Pointer[] array_of_statuses);
}
