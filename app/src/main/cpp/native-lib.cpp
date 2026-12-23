#include <jni.h>
#include <string>
#include "lua.h"
#include "lualib.h"
#include "luacode.h"
static std::string out;
static int hostPrint(lua_State* L) { int n=lua_gettop(L); for(int i=1;i<=n;i++){ if(i>1) out += "\\t"; size_t len=0; const char* s=luaL_tolstring(L,i,&len); if(s) out.append(s,len); lua_pop(L,1);} out += "\\n"; return 0; }
extern "C" JNIEXPORT jstring JNICALL Java_org_oldhacfard_executor_MainActivity_runLuau(JNIEnv* env,jobject,jstring src){ const char* p=env->GetStringUTFChars(src,nullptr); std::string code=p?p:""; if(p) env->ReleaseStringUTFChars(src,p); out.clear(); lua_State* L=luaL_newstate(); if(!L) return env->NewStringUTF("Unable to create Luau state"); luaL_openlibs(L); lua_register(L,"print",hostPrint); int status=luau_load(L,"mobile_test",code.c_str(),code.size(),0); if(status==0) status=lua_pcall(L,0,LUA_MULTRET,0); if(status!=0){ const char* e=lua_tostring(L,-1); out += "Luau error: "; out += e?e:"unknown error"; out += "\\n"; } else if(out.empty()) out="[Success] Script completed (no output)\\n"; lua_close(L); return env->NewStringUTF(out.c_str()); }
