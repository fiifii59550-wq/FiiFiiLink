
cmake_minimum_required(VERSION 3.22.1)

project(fiifiilink)

add_library(
    fiifiilink
    SHARED
    native-lib.cpp
)

find_library(
    log-lib
    log
)

target_link_libraries(
    fiifiilink
    ${log-lib}
)
