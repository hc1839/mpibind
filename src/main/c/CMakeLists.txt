cmake_minimum_required(VERSION 3.7)
project(mpiconst)

# Language settings.

set(CMAKE_C_STANDARD 99)
set(CMAKE_C_STANDARD_REQUIRED ON)
set(CMAKE_C_EXTENSIONS OFF)

# Environment variables.

set(CPATH $ENV{CPATH})
if(NOT WIN32)
  string(REPLACE ":" ";" CPATH "${CPATH}")
endif()

set(C_INCLUDE_PATH $ENV{C_INCLUDE_PATH})
if(NOT WIN32)
  string(REPLACE ":" ";" C_INCLUDE_PATH "${C_INCLUDE_PATH}")
endif()

set(CPLUS_INCLUDE_PATH $ENV{CPLUS_INCLUDE_PATH})
if(NOT WIN32)
  string(REPLACE ":" ";" CPLUS_INCLUDE_PATH "${CPLUS_INCLUDE_PATH}")
endif()

set(LIBRARY_PATH $ENV{LIBRARY_PATH})
if(NOT WIN32)
  string(REPLACE ":" ";" LIBRARY_PATH "${LIBRARY_PATH}")
endif()

# Project libraries and executables.

add_library(
  ${PROJECT_NAME}
  SHARED
  ${PROJECT_SOURCE_DIR}/mpiconst.c
)

target_include_directories(
  ${PROJECT_NAME}
  PUBLIC
  ${CPATH}
  ${C_INCLUDE_PATH}
)

install(
  TARGETS ${PROJECT_NAME}
  DESTINATION .
)
