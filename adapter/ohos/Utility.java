/*
 * Copyright (c) 2021-2025 Huawei Device Co., Ltd.
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package ohos;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * common resource.
 *
 */
public class Utility {
    static final String MODE_HAP = "hap";
    static final String MODE_HAR = "har";
    static final String MODE_APP = "app";
    static final String MODE_INSTALLER = "installer";
    static final String MODE_FAST_APP = "fastApp";
    static final String MODE_MULTI_APP = "multiApp";
    static final String MODE_HQF = "hqf";
    static final String MODE_APPQF = "appqf";
    static final String MODE_RES = "res";
    static final String MODE_HSP = "hsp";
    static final String MODE_HAPADDITION = "hapAddition";
    static final String VERSION_NORMALIZE = "versionNormalize";
    static final String PACKAGE_NORMALIZE = "packageNormalize";
    static final String GENERAL_NORMALIZE = "generalNormalize";
    static final String FALSE_STRING = "false";
    static final String TRUE_STRING = "true";

    private static final String INVALID_PATH = "invalid";
    private static final String CMD_PREFIX = "--";
    private static final Log LOG = new Log(Utility.class.toString());

    private String mode = "";
    private String installerContents = "";
    private String installerManifest;
    private String jsonPath = "";
    private String profilePath = "";
    private String soPath = "";
    private String soDir = "";
    private String abilitySoPath = "";
    private String dexPath = "";
    private String abcPath = "";
    private String indexPath = "";
    private String hapPath = "";
    private String appPath = "";
    private String libPath = "";
    private String resPath = "";
    private String resourcesPath = "";
    private String assetsPath = "";
    private String apkPath = "";
    private String certificatePath = "";
    private String signaturePath = "";
    private String forceRewrite = "false";
    private String deduplicateSo = "false";
    private String deduplistSdkPath = "";
    private boolean deduplistSdkPathSpecified = false;
    private String outPath = "";
    private String packInfoPath = "";
    private String replacePackInfo = "";
    private String encryptPath = "";
    private String pacJsonPath = "";
    private String pkgSdkInfoJsonPath = "";
    private String binPath = "";
    private boolean isCompressNativeLibs = false;
    private String moduleName = "";
    private String harPath = "";
    private String hspPath = "";
    private String jarPath = "";
    private String txtPath = "";
    private String parseMode = "";
    private String deviceType = "";
    private String hapName = "";
    private String sharedLibsPath = "";
    private String unpackApk = "false";
    private String unpackCutEntryApk = "false";
    private String entryCardPath = "";
    private String packRes = "";
    private String packResPath = "";
    private String filePath = "";
    private String jsPath = "";
    private String etsPath = "";
    private String hnpPath = "";
    private String rpcidPath = "";
    private int VersionCode = -1;
    private String buildVersion = "";
    private String VersionName = "";
    private boolean isModuleJson = false;
    private String rpcid = FALSE_STRING;
    private String libs = FALSE_STRING;
    private String cpuAbi = "";
    private boolean isParse = false;
    private String appqfPath = "";
    private String anPath = "";
    private String apPath = "";
    private Boolean isSharedApp = false;
    private Boolean isAppService = false;
    private String mainModuleLimit = "";
    private String normalModuleLimit = "";
    private String totalLimit = "";
    private String atomicServiceEntrySizeLimit = "";
    private String atomicServiceNonEntrySizeLimit = "";
    private int compressLevel = 1;
    private String pkgContextPath = "";
    private String bundleName = "";
    private String absoluteHapPath = "";
    private boolean generateBuildHash = false;
    private boolean buildHashFinish = false;
    private int minCompatibleVersionCode = -1;
    private int minAPIVersion = -1;
    private String compileSdkType = "";
    private String compileSdkVersion = "";
    private int targetAPIVersion = -1;
    private String apiReleaseType = "";
    private String bundleType = "";
    private String installationFree = "";
    private String deliveryWithInstall = "";
    private String deviceTypes = "";
    private List<String> generalNormalizeList = new ArrayList<>();

    private List<String> formattedCpuAbiList = new ArrayList<>();
    private List<String> formattedSoPathList = new ArrayList<>();
    private List<String> formattedAbilitySoPathList = new ArrayList<>();
    private List<String> formattedDexPathList = new ArrayList<>();
    private List<String> formattedAbcPathList = new ArrayList<>();
    private List<String> formattedHapPathList = new ArrayList<>();
    private List<String> formattedHspPathList = new ArrayList<>();
    private List<String> formattedApkPathList = new ArrayList<>();
    private List<String> formattedJarPathList = new ArrayList<>();
    private List<String> formattedTxtPathList = new ArrayList<>();
    private List<String> formattedEntryCardPathList = new ArrayList<>();
    private List<String> formNameList = new ArrayList<>();
    private List<String> formattedAppList = new ArrayList<>();
    private List<String> formattedHapList = new ArrayList<>();

    private List<String> formatedDirList = new ArrayList<>();

    private List<String> formatedHQFList = new ArrayList<>();
    private List<String> formatedABCList = new ArrayList<>();

    private String appList = "";
    private String hapList = "";
    private String dirList = "";
    private String hqfList = "";
    private String hspList = "";
    private String inputList = "";
    private String input = "";
    private String statDuplicate = "";
    private boolean statSuffix = false;
    private String statFileSize = "";
    private boolean isSuccess = true;
    private String existSrcPath = "";
    private String isLibPathRetain = "false";
    private String skillsPath = "";
    private List<String> skillProfileNames = new ArrayList<>();
    private boolean skillProfileNamesLoaded = false;
    private String multiAppExtractTempDir = "";
    private Map<String, List<String>> multiAppExtractedModulesByApp = new HashMap<>();

    /**
     * get the contents directory of the installer command.
     */
    public String getInstallerContents() {
        return installerContents;
    }

    /**
     * set the contents directory of the installer command.
     */
    public void setInstallerContents(String value) {
        installerContents = value;
    }

    /**
     * get the manifest file of the installer command.
     */
    public String getInstallerManifest() {
        return installerManifest;
    }

    /**
     * set the manifest file of the installer command.
     */
    public void setInstallerManifest(String value) {
        installerManifest = value;
    }

    /**
     * set whether the command is in the parse mode.
     */
    public void setIsParse(boolean isParse) {
        this.isParse = isParse;
    }

    /**
     * get whether the command is in the parse mode.
     */
    public boolean getIsParse() {
        return isParse;
    }

    /**
     * get the mode of the packing command.
     */
    public String getMode() {
        return mode;
    }

    /**
     * set the mode of the packing command.
     *
     * @param mode Indicates the mode of the packing command
     */
    public void setMode(String mode) {
        if (!mode.startsWith(CMD_PREFIX)) {
            this.mode = mode;
        }
    }

    /**
     * get the json path of the packing command.
     */
    public String getJsonPath() {
        return jsonPath;
    }

    /**
     * set the json path of the packing command.
     *
     * @param jsonPath Indicates the json path of the packing command
     */
    public void setJsonPath(String jsonPath) {
        if (!jsonPath.startsWith(CMD_PREFIX)) {
            this.jsonPath = getFormattedPath(jsonPath);
            this.skillProfileNames = new ArrayList<>();
            this.skillProfileNamesLoaded = false;
        }
    }

    /**
     * get the profile path of the packing command.
     */
    public String getProfilePath() {
        return profilePath;
    }

    /**
     * set the profile path of the packing command.
     *
     * @param profilePath Indicates the profile path of the packing command
     */
    public void setProfilePath(String profilePath) {
        if (!profilePath.startsWith(CMD_PREFIX)) {
            this.profilePath = getFormattedPath(profilePath);
        }
    }

    /**
     * get the maple so path of the packing command.
     */
    public String getSoPath() {
        return soPath;
    }

    /**
     * set the maple so path of the packing command.
     *
     * @param soPath Indicates the maple so path of the packing command
     */
    public void setSoPath(String soPath) {
        if (!soPath.startsWith(CMD_PREFIX)) {
            this.soPath = soPath;
        }
    }

    /**
     * get the ability so path of the packing command.
     */
    public String getAbilitySoPath() {
        return abilitySoPath;
    }

    /**
     * set the ability so path of the packing command.
     *
     * @param abilitySoPath Indicates the ability so path of the packing command
     */
    public void setAbilitySoPath(String abilitySoPath) {
        if (!abilitySoPath.startsWith(CMD_PREFIX)) {
            this.abilitySoPath = abilitySoPath;
        }
    }

    /**
     * get the maple so dir of the packing command.
     */
    public String getSoDir() {
        return soDir;
    }

    /**
     * set the maple so dir of the packing command.
     *
     * @param soDir Indicates the maple so dir of the packing command
     */
    public void setSoDir(String soDir) {
        if (!soDir.startsWith(CMD_PREFIX)) {
            this.soDir = soDir;
        }
    }

    /**
     * get the dex path of the packing command.
     */
    public String getDexPath() {
        return dexPath;
    }

    /**
     * set the dex path of the packing command.
     *
     * @param dexPath Indicates the dex path of the packing command
     */
    public void setDexPath(String dexPath) {
        if (!dexPath.startsWith(CMD_PREFIX)) {
            this.dexPath = dexPath;
        }
    }

    /**
     * get the abc path of the packing command.
     */
    public String getAbcPath() {
        return abcPath;
    }

    /**
     * set the abc path of the packing command.
     *
     * @param abcPath Indicates the abc path of the packing command
     */
    public void setAbcPath(String abcPath) {
        if (!abcPath.startsWith(CMD_PREFIX)) {
            this.abcPath = abcPath;
        }
    }

    /**
     * get the formatted abc list of the packing command.
     */
    public List<String> getABCList() {
        return formatedABCList;
    }

    /**
     * get the file path of the packing command.
     */
    public String getFilePath() {
        return filePath;
    }

    /**
     * set the file path of the packing command.
     *
     * @param filePath Indicates the file path of the packing command
     */
    public void setFilePath(String filePath) {
        if (!filePath.startsWith(CMD_PREFIX)) {
            this.filePath = filePath;
        }
    }

    /**
     * get the index path of the packing command.
     */
    public String getIndexPath() {
        return indexPath;
    }

    /**
     * set the index path of the packing command.
     *
     * @param indexPath Indicates the index path of the packing command
     */
    public void setIndexPath(String indexPath) {
        if (!indexPath.startsWith(CMD_PREFIX)) {
            this.indexPath = getFormattedPath(indexPath);
        }
    }

    /**
     * get the bin path of the packing command.
     */
    public String getBinPath() {
        return binPath;
    }

    /**
     * set the bin path of the packing command.
     *
     * @param binPath Indicates the bin path of the packing command
     */
    public void setBinPath(String binPath) {
        if (!binPath.startsWith(CMD_PREFIX)) {
            this.binPath = getFormattedPath(binPath);
        }
    }

    /**
     * set whether the config file of the module is module.json.
     */
    public void setIsModuleJson(boolean isModuleJson) {
        this.isModuleJson = isModuleJson;
    }

    /**
     * get whether the config file of the module is module.json.
     */
    public boolean getIsModuleJson() {
        return isModuleJson;
    }

    /**
     * get whether to compress the native libraries.
     */
    public boolean isCompressNativeLibs() {
        return isCompressNativeLibs;
    }

    /**
     * set whether to compress the native libraries.
     */
    public void setIsCompressNativeLibs(boolean isCompress) {
        this.isCompressNativeLibs = isCompress;
    }

    /**
     * get the hap path of the packing command.
     */
    public String getHapPath() {
        return hapPath;
    }

    /**
     * set the hap path of the packing command.
     *
     * @param hapPath Indicates the hap path of the packing command
     */
    public void setHapPath(String hapPath) {
        if (!hapPath.startsWith(CMD_PREFIX)) {
            this.hapPath = hapPath;
            if (MODE_HAPADDITION.equals(this.getMode())) {
                this.absoluteHapPath = getFormattedPath(hapPath);
            }
        }
    }

    /**
     * get the app path of the packing command.
     */
    public String getAppPath() {
        return appPath;
    }

    /**
     * set the app path of the packing command.
     *
     * @param appPath Indicates the app path of the packing command
     */
    public void setAppPath(String appPath) {
        if (!appPath.startsWith(CMD_PREFIX)) {
            this.appPath = appPath;
        }
    }

    /**
     * get the lib path of the packing command.
     */
    public String getLibPath() {
        return libPath;
    }

    /**
     * set the lib path of the packing command.
     *
     * @param libPath Indicates the lib path of the packing command
     */
    public void setLibPath(String libPath) {
        if (!libPath.startsWith(CMD_PREFIX)) {
            this.libPath = getFormattedPath(libPath);
        }
    }

    /**
     * get the res path of the packing command.
     */
    public String getResPath() {
        return resPath;
    }

    /**
     * set the res path of the packing command.
     *
     * @param resPath Indicates the res path of the packing command
     */
    public void setResPath(String resPath) {
        if (!resPath.startsWith(CMD_PREFIX)) {
            this.resPath = getFormattedPath(resPath);
        }
    }

    /**
     * get the resources path of the packing command.
     */
    public String getResourcesPath() {
        return resourcesPath;
    }

    /**
     * set the resources path of the packing command.
     *
     * @param resourcesPath Indicates the resources path of the packing command
     */
    public void setResourcesPath(String resourcesPath) {
        if (!resourcesPath.startsWith(CMD_PREFIX)) {
            this.resourcesPath = getFormattedPath(resourcesPath);
        }
    }

    /**
     * get the assets path of the packing command.
     */
    public String getAssetsPath() {
        return assetsPath;
    }

    /**
     * set the assets path of the packing command.
     *
     * @param assetsPath Indicates the assets path of the packing command
     */
    public void setAssetsPath(String assetsPath) {
        if (!assetsPath.startsWith(CMD_PREFIX)) {
            this.assetsPath = getFormattedPath(assetsPath);
        }
    }

    /**
     * get the module name of the packing command.
     *
     * @return the module name, or an empty string if it is null
     */
    public String getModuleName() {
        if (moduleName == null) {
            moduleName = "";
        }
        return moduleName;
    }

    /**
     * set the module name of the packing command.
     */
    public void setModuleName(String moduleName) {
        this.moduleName = moduleName;
    }

    /**
     * get the shell apk path of the packing command.
     */
    public String getApkPath() {
        return apkPath;
    }

    /**
     * set the shell apk path of the packing command.
     *
     * @param apkPath Indicates the shell apk path of the packing command
     */
    public void setApkPath(String apkPath) {
        if (!apkPath.startsWith(CMD_PREFIX)) {
            this.apkPath = apkPath;
        }
    }

    /**
     * get the certificate path of the packing command.
     */
    public String getCertificatePath() {
        return certificatePath;
    }

    /**
     * set the certificate path of the packing command.
     *
     * @param certificatePath Indicates the certificate path of the packing command
     */
    public void setCertificatePath(String certificatePath) {
        if (!certificatePath.startsWith(CMD_PREFIX)) {
            this.certificatePath = getFormattedPath(certificatePath);
        }
    }

    /**
     * get the signature path of the packing command.
     */
    public String getSignaturePath() {
        return signaturePath;
    }

    /**
     * set the signature path of the packing command.
     *
     * @param signaturePath Indicates the signature path of the packing command
     */
    public void setSignaturePath(String signaturePath) {
        if (!signaturePath.startsWith(CMD_PREFIX)) {
            this.signaturePath = getFormattedPath(signaturePath);
        }
    }

    /**
     * get the force flag of the packing command.
     */
    public String getForceRewrite() {
        return forceRewrite;
    }

    /**
     * set the force flag of the packing command.
     *
     * @param forceRewrite Indicates the force flag of the packing command
     */
    public void setForceRewrite(String forceRewrite) {
        if (!forceRewrite.startsWith(CMD_PREFIX)) {
            this.forceRewrite = forceRewrite.toLowerCase(Locale.ENGLISH);
        }
    }

    /**
     * get whether to deduplicate so files in the app.
     */
    public boolean isDeduplicateSo() {
        return Boolean.parseBoolean(deduplicateSo);
    }

    /**
     * get the deduplicate-so value of the packing command.
     */
    public String getDeduplicateSo() {
        return deduplicateSo;
    }

    /**
     * set the deduplicate-so value of the packing command.
     *
     * @param deduplicateSo Indicates the deduplicate-so value of the packing command
     */
    public void setDeduplicateSo(String deduplicateSo) {
        if (!deduplicateSo.startsWith(CMD_PREFIX)) {
            this.deduplicateSo = deduplicateSo;
        }
    }

    /**
     * get the deduplist sdk path of the packing command.
     */
    public String getDeduplistSdkPath() {
        return deduplistSdkPath;
    }

    /**
     * get whether the deduplist sdk path is specified.
     */
    public boolean isDeduplistSdkPathSpecified() {
        return deduplistSdkPathSpecified;
    }

    /**
     * set the deduplist sdk path of the packing command.
     *
     * @param deduplistSdkPath Indicates the deduplist sdk path of the packing command
     */
    public void setDeduplistSdkPath(String deduplistSdkPath) {
        this.deduplistSdkPathSpecified = true;
        if (!deduplistSdkPath.startsWith(CMD_PREFIX)) {
            this.deduplistSdkPath = deduplistSdkPath;
        }
    }

    /**
     * get the out path of the packing command.
     */
    public String getOutPath() {
        return outPath;
    }

    /**
     * set the out path of the packing command.
     *
     * @param outPath Indicates the out path of the packing command
     */
    public void setOutPath(String outPath) {
        if (!outPath.startsWith(CMD_PREFIX)) {
            this.outPath = getFormattedPath(outPath);
        }
    }

    /**
     * get the pack.info path of the packing command.
     */
    public String getPackInfoPath() {
        return packInfoPath;
    }

    /**
     * set the pack.info path of the packing command.
     *
     * @param packInfoPath Indicates the pack.info path of the packing command
     */
    public void setPackInfoPath(String packInfoPath) {
        if (!packInfoPath.startsWith(CMD_PREFIX)) {
            this.packInfoPath = getFormattedPath(packInfoPath);
        }
    }

    /**
     * get the replace-pack-info value of the packing command.
     */
    public String getReplacePackInfo() {
        return replacePackInfo;
    }

    /**
     * set the replace-pack-info value of the packing command.
     */
    public void setReplacePackInfo(String replacePackInfo) {
        this.replacePackInfo = replacePackInfo;
    }

    /**
     * get whether to replace the pack.info.
     */
    public boolean isReplacePackInfo() {
        return !replacePackInfo.equals(FALSE_STRING);
    }

    /**
     * get the encrypt path of the packing command.
     */
    public String getEncryptPath() {
        return encryptPath;
    }

    /**
     * set the encrypt path of the packing command.
     *
     * @param encryptPath Indicates the encrypt path of the packing command
     */
    public void setEncryptPath(String encryptPath) {
        if (!encryptPath.startsWith(CMD_PREFIX)) {
            this.encryptPath = getFormattedPath(encryptPath);
        }
    }

    /**
     * get the pac.json path of the packing command.
     */
    public String getPacJsonPath() {
        return pacJsonPath;
    }

    /**
     * set the pac.json path of the packing command.
     */
    public void setPacJsonPath(String pacJsonPath) {
        this.pacJsonPath = pacJsonPath;
    }

    /**
     * get the pkgSdkInfo.json path of the packing command.
     */
    public String getPkgSdkInfoJsonPath() {
        return pkgSdkInfoJsonPath;
    }

    /**
     * set the pkgSdkInfo.json path of the packing command.
     */
    public void setPkgSdkInfoJsonPath(String pkgSdkInfoJsonPath) {
        this.pkgSdkInfoJsonPath = pkgSdkInfoJsonPath;
    }

    /**
     * get the jar path of the packing command.
     */
    public String getJarPath() {
        return jarPath;
    }

    /**
     * set the jar path of the packing command.
     *
     * @param jarPath Indicates the jar path of the packing command
     */
    public void setJarPath(String jarPath) {
        if (!jarPath.startsWith(CMD_PREFIX)) {
            this.jarPath = jarPath;
        }
    }

    /**
     * get the txt path of the packing command.
     */
    public String getTxtPath() {
        return txtPath;
    }

    /**
     * set the txt path of the packing command.
     *
     * @param txtPath Indicates the txt path of the packing command
     */
    public void setTxtPath(String txtPath) {
        if (!txtPath.startsWith(CMD_PREFIX)) {
            this.txtPath = txtPath;
        }
    }

    /**
     * get the har path of the packing command.
     */
    public String getHarPath() {
        return harPath;
    }

    /**
     * set the har path of the packing command.
     *
     * @param harPath Indicates the har path of the packing command
     */
    public void setHarPath(String harPath) {
        if (!harPath.startsWith(CMD_PREFIX)) {
            this.harPath = harPath;
        }
    }

    /**
     * set the hsp path of the packing command.
     *
     * @param hspPath Indicates the hsp path of the packing command
     */
    public void setHspPath(String hspPath) {
        if (!hspPath.startsWith(CMD_PREFIX)) {
            this.hspPath = hspPath;
        }
    }

    /**
     * get the hsp path of the packing command.
     */
    public String getHspPath() {
        return hspPath;
    }

    /**
     * get the parse mode of the unpacking command.
     */
    public String getParseMode() {
        return parseMode;
    }

    /**
     * set the parse mode of the unpacking command.
     *
     * @param parseMode Indicates the parse mode of the unpacking command
     */
    public void setParseMode(String parseMode) {
        if (!parseMode.startsWith(CMD_PREFIX)) {
            this.parseMode = parseMode;
        }
    }

    /**
     * get the device type of the unpacking command.
     */
    public String getDeviceType() {
        return deviceType;
    }

    /**
     * set the device type of the unpacking command.
     *
     * @param deviceType Indicates the device type of the unpacking command
     */
    public void setDeviceType(String deviceType) {
        if (!deviceType.startsWith(CMD_PREFIX)) {
            this.deviceType = deviceType;
        }
    }

    /**
     * get the unpackapk value of the unpacking command.
     */
    public String getUnpackApk() {
        return unpackApk;
    }

    /**
     * set the unpackapk value of the unpacking command.
     */
    public void setUnpackApk(String unpackApk) {
        this.unpackApk = unpackApk;
    }

    /**
     * get the unpack-cut-entry value of the unpacking command.
     */
    public String getUnpackCutEntryApk() {
        return unpackCutEntryApk;
    }

    /**
     * set the unpack-cut-entry value of the unpacking command.
     */
    public void setUnpackCutEntryApk(String unpackCutEntryApk) {
        this.unpackCutEntryApk = unpackCutEntryApk;
    }

    /**
     * get the hap name of the unpacking command.
     */
    public String getHapName() {
        return hapName;
    }

    /**
     * set the hap name of the unpacking command.
     *
     * @param hapName Indicates the hap name of the unpacking command
     */
    public void setHapName(String hapName) {
        if (!hapName.startsWith(CMD_PREFIX)) {
            this.hapName = hapName;
        }
    }

    /**
     * get the shared libs path of the packing command.
     */
    public String getSharedLibsPath() {
        return sharedLibsPath;
    }

    /**
     * set the shared libs path of the packing command.
     *
     * @param sharedLibsPath Indicates the shared libs path of the packing command
     */
    public void setSharedLibsPath(String sharedLibsPath) {
        if (!sharedLibsPath.startsWith(CMD_PREFIX)) {
            this.sharedLibsPath = sharedLibsPath;
        }
    }

    /**
     * get the entrycard path of the packing command.
     */
    public String getEntryCardPath() {
        return entryCardPath;
    }

    /**
     * set the entrycard path of the packing command.
     *
     * @param entryCardPath Indicates the entrycard path of the packing command
     */
    public void setEntryCardPath(String entryCardPath) {
        if (!entryCardPath.startsWith(CMD_PREFIX)) {
            this.entryCardPath = entryCardPath;
        }
    }

    /**
     * get the pack res value of the packing command.
     */
    public String getPackRes() {
        return packRes;
    }

    /**
     * set the pack res value of the packing command.
     */
    public void setPackRes(String packRes) {
        this.packRes = packRes;
    }

    /**
     * get the pack res path of the packing command.
     */
    public String getPackResPath() {
        return packResPath;
    }

    /**
     * set the pack res path of the packing command.
     */
    public void setPackResPath(String packResPath) {
        this.packResPath = packResPath;
    }

    public String getJsPath() { return jsPath; }

    public void setJsPath(String jsPath) { this.jsPath = jsPath; }

    public String getEtsPath() { return etsPath; }

    public void setEtsPath(String etsPath) { this.etsPath = etsPath; }

    public String getHnpPath() { return hnpPath; }

    public void setHnpPath(String hnpPath) { this.hnpPath = hnpPath; }

    /**
     * get the rpcid path of the packing command.
     */
    public String getRpcidPath() {
        return rpcidPath;
    }

    /**
     * set the rpcid path of the packing command.
     */
    public void setRpcidPath(String rpcidPath) {
        this.rpcidPath = rpcidPath;
    }

    public String getRpcid() { return rpcid; }

    /**
     * set the rpcid value of the packing command.
     */
    public void setRpcid(String rpcid) {
        this.rpcid = rpcid;
    }

    /**
     * get the libs value of the packing command.
     */
    public String getLibs() {
        return libs;
    }

    /**
     * set the libs value of the packing command.
     */
    public void setLibs(String libs) {
        this.libs = libs;
    }

    /**
     * get the cpu abis of the packing command.
     */
    public String getCpuAbis() {
        return cpuAbi;
    }

    /**
     * set the cpu abis of the packing command.
     */
    public void setCpuAbis(String cpuAbi) {
        this.cpuAbi = cpuAbi;
    }

    /**
     * get the version name of the application.
     */
    public String getVersionName() {
        return VersionName;
    }

    /**
     * set the version name of the application.
     */
    public void setVersionName(String VersionName) {
        this.VersionName = VersionName;
    }

    /**
     * get the version code of the application.
     */
    public int getVersionCode() {
        return VersionCode;
    }

    /**
     * set the version code of the application.
     */
    public void setVersionCode(int VersionCode) {
        this.VersionCode = VersionCode;
    }

    /**
     * get the build version of the application.
     */
    public String getBuildVersion() {
        return buildVersion;
    }

    /**
     * set the build version of the application.
     */
    public void setBuildVersion(String buildVersion) {
        this.buildVersion = buildVersion;
    }

    /**
     * get the formatted cpu abi list of the packing command.
     */
    public List<String> getFormattedCpuAbiList() {
        return formattedCpuAbiList;
    }

    /**
     * get the formatted so path list of the packing command.
     */
    public List<String> getFormattedSoPathList() {
        return formattedSoPathList;
    }

    /**
     * get the formatted ability so path list of the packing command.
     */
    public List<String> getFormattedAbilitySoPathList() {
        return formattedAbilitySoPathList;
    }

    /**
     * get the formatted dex path list of the packing command.
     */
    public List<String> getFormattedDexPathList() {
        return formattedDexPathList;
    }

    /**
     * get the formatted abc path list of the packing command.
     */
    public List<String> getFormattedAbcPathList() {
        return formattedAbcPathList;
    }

    /**
     * get the formatted hap path list of the packing command.
     */
    public List<String> getFormattedHapPathList() {
        return formattedHapPathList;
    }

    /**
     * get the formatted hsp path list of the packing command.
     */
    public List<String> getFormattedHspPathList() {
        return formattedHspPathList;
    }

    /**
     * get the formatted apk path list of the packing command.
     */
    public List<String> getFormattedApkPathList() {
        return formattedApkPathList;
    }

    /**
     * get the formatted jar path list of the packing command.
     */
    public List<String> getFormattedJarPathList() {
        return formattedJarPathList;
    }

    /**
     * get the formatted txt path list of the packing command.
     */
    public List<String> getFormattedTxtPathList() {
        return formattedTxtPathList;
    }

    /**
     * get the formatted app list of the packing command.
     */
    public List<String> getFormattedAppList() {
        return formattedAppList;
    }

    /**
     * get the formatted hap list of the packing command.
     */
    public List<String> getFormattedHapList() {
        return formattedHapList;
    }

    /**
     * set the app list of the packing command.
     */
    public void setAppList(String appList) {
        this.appList = appList;
    }

    /**
     * get the app list of the packing command.
     */
    public String getAppList() {
        return this.appList;
    }

    /**
     * set the hap list of the packing command.
     */
    public void setHapList(String hapList) {
        this.hapList = hapList;
    }

    /**
     * get the hap list of the packing command.
     */
    public String getHapList() {
        return this.hapList;
    }

    /**
     * get the dir list of the packing command.
     */
    public String getDirList() {
        return this.dirList;
    }

    /**
     * set the dir list of the packing command.
     */
    public void setDirList(String dirList) {
        this.dirList = dirList;
    }

    /**
     * get the formatted dir list of the packing command.
     */
    public List<String> getFormatedDirList() {
        return this.formatedDirList;
    }

    /**
     * get dEntryCard path
     *
     * @return formattedEntryCardPathList
     */
    public List<String> getformattedEntryCardPathList() {
        return formattedEntryCardPathList;
    }

    /**
     * get the temp dir for extracting apps in the multiApp mode.
     */
    public String getMultiAppExtractTempDir() {
        return multiAppExtractTempDir;
    }

    /**
     * set the temp dir for extracting apps in the multiApp mode.
     */
    public void setMultiAppExtractTempDir(String multiAppExtractTempDir) {
        this.multiAppExtractTempDir = multiAppExtractTempDir;
    }

    /**
     * get the module paths extracted from the app in the multiApp mode.
     */
    public List<String> getMultiAppExtractedModules(String appPath) {
        return multiAppExtractedModulesByApp.getOrDefault(appPath, new ArrayList<>());
    }

    /**
     * cache the module paths extracted from the app in the multiApp mode.
     */
    public void putMultiAppExtractedModules(String appPath, List<String> modulePaths) {
        multiAppExtractedModulesByApp.put(appPath, new ArrayList<>(modulePaths));
    }

    /**
     * clear the cache of the modules extracted in the multiApp mode.
     */
    public void clearMultiAppExtractedModulesCache() {
        multiAppExtractTempDir = "";
        multiAppExtractedModulesByApp.clear();
    }

    /**
     * get canonical path
     *
     * @param path path input
     * @return formatted path
     */
    public String getFormattedPath(String path) {
        if (path == null || path.isEmpty()) {
            return "";
        }

        File file = new File(path);
        String canonicalPath;
        try {
            canonicalPath = file.getCanonicalPath();
        } catch (IOException exception) {
            canonicalPath = INVALID_PATH;
            LOG.error(PackingToolErrMsg.IO_EXCEPTION.toString(
                    "Get formatted path exist IOException: " + exception.getMessage()));
        }
        return canonicalPath;
    }

    /**
     * close stream.
     *
     * @param stream stream to close
     */
    static void closeStream(Closeable stream) {
        if (stream != null) {
            try {
                stream.close();
            } catch (IOException exception) {
                LOG.error(PackingToolErrMsg.CLOSE_STREAM_EXCEPTION.toString(
                    "Close stream exist IOException: " + exception.getMessage()));
            }
        }
    }

    /**
     * Add form name.
     *
     * @param formName the name of form
     */
    public void addFormNameList(String formName) {
        this.formNameList.add(formName);
    }

    /**
     * Get all form names
     *
     * @return all form names
     */
    public List<String> getFormNameList() {
        return formNameList;
    }

    /**
     * get the hqf list of the packing command.
     */
    public String getHqfList() {
        return hqfList;
    }

    /**
     * set the hqf list of the packing command.
     */
    public void setHqfList(String hqfList) {
        this.hqfList = hqfList;
    }

    /**
     * get the formatted hqf list of the packing command.
     */
    public List<String> getFormatedHQFList() {
        return formatedHQFList;
    }

    /**
     * set the formatted hqf list of the packing command.
     */
    public void setFormatedHQFList(List<String> formatedHQFList) {
        this.formatedHQFList = formatedHQFList;
    }

    /**
     * set the appqf path of the packing command.
     */
    public void setAPPQFPath(String appqfPath) {
        this.appqfPath = appqfPath;
    }

    /**
     * get the appqf path of the packing command.
     */
    public String getAPPQFPath() {
        return this.appqfPath;
    }

    /**
     * set the an path of the packing command.
     */
    public void setANPath(String anPath) {
        this.anPath = anPath;
    }

    /**
     * get the an path of the packing command.
     */
    public String getANPath() {
        return this.anPath;
    }

    /**
     * set the ap path of the packing command.
     */
    public void setAPPath(String apPath) {
        this.apPath = apPath;
    }

    /**
     * get the ap path of the packing command.
     */
    public String getAPPath() {
        return this.apPath;
    }

    /**
     * get the absolute hap path of the packing command.
     */
    public String getAbsoluteHapPath() {
        return this.absoluteHapPath;
    }

    /**
     * set the absolute hap path of the packing command.
     *
     * @param absoluteHapPath Indicates the absolute hap path of the packing command
     */
    public void setAbsoluteHapPath(String absoluteHapPath) {
        if (!absoluteHapPath.startsWith(CMD_PREFIX)) {
            this.absoluteHapPath = getFormattedPath(absoluteHapPath);
        }
    }

    /**
     * set whether the app is a shared app.
     */
    public void setIsSharedApp(boolean isSharedApp) {
        this.isSharedApp = isSharedApp;
    }

    /**
     * get whether the app is a shared app.
     */
    public Boolean getSharedApp() {
        return isSharedApp;
    }

    /**
     * set whether the app is an app service.
     */
    public void setIsAppService(boolean isAppService) {
        this.isAppService = isAppService;
    }

    /**
     * get whether the app is an app service.
     */
    public Boolean getIsAppService() {
        return isAppService;
    }

    /**
     * get the size limit of the main module.
     */
    public String getMainModuleLimit() {
        return mainModuleLimit;
    }

    /**
     * set the size limit of the main module.
     */
    public void setMainModuleLimit(String limit) {
        this.mainModuleLimit = limit;
    }

    /**
     * get the size limit of the normal module.
     */
    public String getNormalModuleLimit() {
        return normalModuleLimit;
    }

    /**
     * set the size limit of the normal module.
     */
    public void setNormalModuleLimit(String limit) {
        this.normalModuleLimit = limit;
    }

    /**
     * get the total size limit of the atomic service.
     */
    public String getAtomicServiceTotalSizeLimit() {
        return totalLimit;
    }

    /**
     * set the total size limit of the atomic service.
     */
    public void setAtomicServiceTotalSizeLimit(String limit) {
        this.totalLimit = limit;
    }

    /**
     * get the entry size limit of the atomic service.
     */
    public String getAtomicServiceEntrySizeLimit() {
        return atomicServiceEntrySizeLimit;
    }

    /**
     * set the entry size limit of the atomic service.
     */
    public void setAtomicServiceEntrySizeLimit(String limit) {
        this.atomicServiceEntrySizeLimit = limit;
    }

    /**
     * get the non-entry size limit of the atomic service.
     */
    public String getAtomicServiceNonEntrySizeLimit() {
        return atomicServiceNonEntrySizeLimit;
    }

    /**
     * set the non-entry size limit of the atomic service.
     */
    public void setAtomicServiceNonEntrySizeLimit(String limit) {
        this.atomicServiceNonEntrySizeLimit = limit;
    }

    /**
     * get the compress level of the packing command.
     */
    public int getCompressLevel() {
        return compressLevel;
    }

    /**
     * set the compress level of the packing command.
     */
    public void setCompressLevel(int compressLevel) {
        this.compressLevel = compressLevel;
    }

    /**
     * get the pkg context path of the packing command.
     */
    public String getPkgContextPath() {
        return pkgContextPath;
    }

    /**
     * set the pkg context path of the packing command.
     */
    public void setPkgContextPath(String pkgContextPath) {
        this.pkgContextPath = pkgContextPath;
    }

    /**
     * get the bundle name of the application.
     */
    public String getBundleName() {
        return bundleName;
    }

    /**
     * set the bundle name of the application.
     */
    public void setBundleName(String bundleName) {
        this.bundleName = bundleName;
    }

    /**
     * get the hsp list of the packing command.
     */
    public String getHspList() {
        return hspList;
    }

    /**
     * set the hsp list of the packing command.
     */
    public void setHspList(String hspList) {
        this.hspList = hspList;
    }

    /**
     * set whether to generate the build hash.
     */
    public void setGenerateBuildHash(boolean generateBuildHash) {
        this.generateBuildHash = generateBuildHash;
    }

    /**
     * get whether to generate the build hash.
     */
    public boolean getGenerateBuildHash() {
        return generateBuildHash;
    }

    /**
     * set whether the build hash generation is finished.
     */
    public void setBuildHashFinish(boolean buildHashFinish) {
        this.buildHashFinish = buildHashFinish;
    }

    /**
     * get whether the build hash generation is finished.
     */
    public boolean isBuildHashFinish() {
        return buildHashFinish;
    }

    /**
     * get the input list of the scan command.
     */
    public String getInputList() {
        return inputList;
    }

    /**
     * set the input list of the scan command.
     */
    public void setInputList(String inputList) {
        this.inputList = inputList;
    }

    /**
     * get the input path of the scan command.
     */
    public String getInput() {
        return input;
    }

    /**
     * set the input path of the scan command.
     */
    public void setInput(String input) {
        this.input = getFormattedPath(input);
    }

    /**
     * get the stat-duplicate value of the scan command.
     */
    public String getStatDuplicate() {
        return statDuplicate;
    }

    /**
     * set the stat-duplicate value of the scan command.
     */
    public void setStatDuplicate(String statDuplicate) {
        this.statDuplicate = statDuplicate;
    }

    /**
     * get the stat-suffix value of the scan command.
     */
    public boolean getStatSuffix() {
        return statSuffix;
    }

    /**
     * set the stat-suffix value of the scan command.
     */
    public void setStatSuffix(boolean statSuffix) {
        this.statSuffix = statSuffix;
    }

    /**
     * get the stat-file-size value of the scan command.
     */
    public String getStatFileSize() {
        return statFileSize;
    }

    /**
     * set the stat-file-size value of the scan command.
     */
    public void setStatFileSize(String statFileSize) {
        this.statFileSize = statFileSize;
    }

    /**
     * get the min compatible version code of the application.
     */
    public int getMinCompatibleVersionCode() {
        return minCompatibleVersionCode;
    }

    /**
     * set the min compatible version code of the application.
     */
    public void setMinCompatibleVersionCode(int minCompatibleVersionCode) {
        this.minCompatibleVersionCode = minCompatibleVersionCode;
    }

    /**
     * get the min api version of the application.
     */
    public int getMinAPIVersion() {
        return minAPIVersion;
    }

    /**
     * set the min api version of the application.
     */
    public void setMinAPIVersion(int minAPIVersion) {
        this.minAPIVersion = minAPIVersion;
    }

    /**
     * get the target api version of the application.
     */
    public int getTargetAPIVersion() {
        return targetAPIVersion;
    }

    /**
     * set the target api version of the application.
     */
    public void setTargetAPIVersion(int targetAPIVersion) {
        this.targetAPIVersion = targetAPIVersion;
    }

    /**
     * get the api release type of the application.
     */
    public String getApiReleaseType() {
        return apiReleaseType;
    }

    /**
     * set the api release type of the application.
     */
    public void setApiReleaseType(String apiReleaseType) {
        this.apiReleaseType = apiReleaseType;
    }

    /**
     * get the bundle type of the application.
     */
    public String getBundleType() {
        return bundleType;
    }

    /**
     * set the bundle type of the application.
     */
    public void setBundleType(String bundleType) {
        this.bundleType = bundleType;
    }

    /**
     * get the delivery-with-install value of the application.
     */
    public String getDeliveryWithInstall() {
        return deliveryWithInstall;
    }

    /**
     * set the delivery-with-install value of the application.
     */
    public void setDeliveryWithInstall(String deliveryWithInstall) {
        this.deliveryWithInstall = deliveryWithInstall;
    }

    /**
     * get the installation-free value of the application.
     */
    public String getInstallationFree() {
        return installationFree;
    }

    /**
     * set the installation-free value of the application.
     */
    public void setInstallationFree(String installationFree) {
        this.installationFree = installationFree;
    }

    /**
     * get the device types of the application.
     */
    public String getDeviceTypes() {
        return deviceTypes;
    }

    /**
     * set the device types of the application.
     */
    public void setDeviceTypes(String deviceTypes) {
        this.deviceTypes = deviceTypes;
    }

    /**
     * add a field name to the general normalize list.
     */
    public void addGeneralNormalizeList(String generalNormalize) {
        this.generalNormalizeList.add(generalNormalize);
    }

    /**
     * get the field names to be normalized in the general normalize mode.
     */
    public List<String> getGeneralNormalizeList() {
        return generalNormalizeList;
    }

    /**
     * get the flag of whether the command parameters are valid.
     */
    public Boolean getParameterIsInvalid() {
        return isSuccess;
    }

    /**
     * set the flag of whether the command parameters are valid.
     */
    public void setParameterIsInvalid(Boolean isSuccess) {
        this.isSuccess = isSuccess;
    }

    /**
     * get the exist src path of the command.
     */
    public String getExistSrcPath() {
        return existSrcPath;
    }

    /**
     * set the exist src path of the command.
     *
     * @param existSrcPath Indicates the exist src path of the command
     */
    public void setExistSrcPath(String existSrcPath) {
        if (!existSrcPath.startsWith(CMD_PREFIX)) {
            this.existSrcPath = getFormattedPath(existSrcPath);
        }
    }

    /**
     * get the lib-path-retain value of the command.
     */
    public String getLibPathRetain() {
        return isLibPathRetain;
    }

    /**
     * set the lib-path-retain value of the command.
     *
     * @param isLibPathRetain Indicates the lib-path-retain value of the command
     */
    public void setLibPathRetain(String isLibPathRetain) {
        if (!isLibPathRetain.startsWith(CMD_PREFIX)) {
            this.isLibPathRetain = isLibPathRetain.toLowerCase(Locale.ENGLISH);
        }
    }

    /**
     * get the skills path of the command.
     */
    public String getSkillsPath() {
        return skillsPath;
    }

    /**
     * set the skills path of the command.
     *
     * @param skillsPath Indicates the skills path of the command
     */
    public void setSkillsPath(String skillsPath) {
        if (!skillsPath.startsWith(CMD_PREFIX)) {
            this.skillsPath = getFormattedPath(skillsPath);
        }
    }

    /**
     * get the profile names under the skills path.
     */
    public List<String> getSkillProfileNames() {
        return skillProfileNames;
    }

    /**
     * set the profile names under the skills path and mark them as loaded.
     */
    public void setSkillProfileNames(List<String> skillProfileNames) {
        this.skillProfileNames = skillProfileNames;
        this.skillProfileNamesLoaded = true;
    }

    /**
     * get whether the profile names under the skills path are loaded.
     */
    public boolean isSkillProfileNamesLoaded() {
        return skillProfileNamesLoaded;
    }
}
