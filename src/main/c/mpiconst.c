#include <mpi.h>

void *getMPI_BYTE(void) {
    return (void *) MPI_BYTE;
}

void *getMPI_CHAR(void) {
    return (void *) MPI_CHAR;
}

void *getMPI_COMM_WORLD(void) {
    return (void *) MPI_COMM_WORLD;
}

void *getMPI_ERRCODES_IGNORE(void) {
    return (void *) MPI_ERRCODES_IGNORE;
}

void *getMPI_INFO_NULL(void) {
    return (void *) MPI_INFO_NULL;
}

void *getMPI_STATUS_IGNORE(void) {
    return (void *) MPI_STATUS_IGNORE;
}

void *getMPI_WCHAR(void) {
    return (void *) MPI_WCHAR;
}

long getSizeof_MPI_Comm(void) {
    return (long) sizeof(MPI_Comm);
}

long getSizeof_MPI_Group(void) {
    return (long) sizeof(MPI_Group);
}

long getSizeof_MPI_Info(void) {
    return (long) sizeof(MPI_Info);
}

long getSizeof_MPI_Request(void) {
    return (long) sizeof(MPI_Request);
}

long getSizeof_MPI_Status(void) {
    return (long) sizeof(MPI_Status);
}
