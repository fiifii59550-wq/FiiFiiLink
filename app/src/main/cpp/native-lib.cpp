
#include <jni.h>
#include <string>

extern "C"
JNIEXPORT jstring JNICALL
Java_com_fiifii_link_MainActivity_nativeEngineStatus(
    JNIEnv* env,
    jobject
) {
    const std::string status =
        "FiiFiiLink native layer ready";

    return env->NewStringUTF(status.c_str());
}
