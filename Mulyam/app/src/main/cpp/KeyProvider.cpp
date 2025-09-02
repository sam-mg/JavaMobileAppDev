#include "secrets.h"
#include <jni.h>
#include <string>

extern "C"
JNIEXPORT jstring JNICALL
Java_com_jd_1s4nd_1b0x_mulyam_KeyProvider_getSecretKey(JNIEnv *env, jobject thiz) {
    return env->NewStringUTF(MULYAM_AES_CBC_SECRET_KEY);
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_jd_1s4nd_1b0x_mulyam_KeyProvider_getIv(JNIEnv *env, jobject thiz) {
    return env->NewStringUTF(MULYAM_AES_CBC_IV);
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_jd_1s4nd_1b0x_mulyam_KeyProvider_getEncryptedCurrencyApiKey(JNIEnv *env, jobject thiz) {
    return env->NewStringUTF(MULYAM_AES_CBC_ENCRYPTED_CURRENCY_API_KEY);
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_jd_1s4nd_1b0x_mulyam_KeyProvider_getEncryptedYahooFinanceApiKey(JNIEnv *env,jobject thiz) {
    return env->NewStringUTF(MULYAM_AES_CBC_ENCRYPTED_YAHOO_FINANCE_API_KEY);
}