package open.dolphin.orca.orcaapi;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.nio.file.Path;
import java.security.GeneralSecurityException;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import open.dolphin.common.util.SimpleHttpClient;
import open.dolphin.common.util.JsonConverter;
import open.dolphin.common.util.OrcaXml2;
import open.dolphin.common.util.SSLUtil;
import open.dolphin.common.util.UriBuilder;
import open.dolphin.orca.HostData;
import open.dolphin.orca.orcaapi.bean.*;
import open.dolphin.orca.pushapi.bean.PushResponse;

/**
 * OrcaApi.
 *
 * @author pns
 * @author modified by masuda, Masuda Naika
 */
public class OrcaApi implements IOrcaApi {

    private static final OrcaApi ORCA_API;

    private SimpleHttpClient client;
    private HostData hostData;

    static {
        ORCA_API = new OrcaApi();
    }

    private OrcaApi() {
//        client = new SimpleHttpClient().create().setUTF8();
    }

    /**
     * OrcaApi のインスタンス.
     *
     * @return OrcaApi
     */
    public static OrcaApi getInstance() {
        return ORCA_API;
    }

    public HostData getHostData() {
        return hostData;
    }

    public void setHostData(HostData hostData) {

        this.hostData = hostData;
        client = SimpleHttpClient.newClient().setUTF8();

        // API keyが設定されていればWebORCA cloudとする。
        String apiKey = hostData.getWebOrcaApiKey().trim();
        if (!apiKey.isEmpty()) {
            try {
                Path p12 = Path.of(hostData.getWebOrcaP12());
                Path passwd = Path.of(hostData.getWebOrcaPass());
                SSLContext sslContext = SSLUtil.getSslContext(p12, passwd);
                HostnameVerifier hostnameVerifier = SSLUtil.getHostnameVerifier();
                client.setSSLContext(sslContext, hostnameVerifier);
                String apiUser = hostData.getWebOrcaApiUser();
                client.setBasicAuth(apiUser, apiKey);
            } catch (IOException | GeneralSecurityException ex) {
            }
        } else {
            client.setBasicAuth(hostData.getUserId(), hostData.getPassword());
        }
    }

    public SimpleHttpClient getHttpClient() {
        return client;
    }

    /**
     * 患者基本情報の取得.（GET:/api01rv2/patientgetv2?id=xxxx）
     * https://www.orca.med.or.jp/receipt/tec/api/patientget.html
     * @param id 患者 id
     * @return Xml_patientinfov2res
     * @throws java.lang.Exception
     */
    @Override
    public Xml_patientinfov2res getPatientinfores(String id) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.PATIENTGETV2);
        URI uri = new UriBuilder().path(url).queryParam("id", id).build();
        return apiGetXml(uri, Xml_patientinfov2res.class);
    }

    /**
     * 予約.（POST:/orca14/appointmodv2?class=01）
     * https://www.orca.med.or.jp/receipt/tec/api/appointmod.html
     * @param req Xml_appointv2req
     * @param classNum class=01(予約受付), class=02(予約取消)
     * @return Xml_appointv2res
     * @throws java.lang.Exception
     */
    @Override
    public Xml_appointv2res getAppintres(Xml_appointv2req req, String classNum) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.APPOINTMODV2);
        URI uri = new UriBuilder().path(url).queryParam("class", classNum).build();
        return apiPostXml(uri, req, Xml_appointv2res.class);
    }

    /**
     * 中途終了データ作成.（POST:/api21/medicalmodv2?class=01）
     * https://www.orca.med.or.jp/receipt/tec/api/medicalmod.html
     * @param req Xml_medicalv2req
     * @param classNum class=01(登録), class=02(削除), class=03(変更), class=04(外来追加), class=05(確定前)
     * @return Xml_medicalv2res
     * @throws java.lang.Exception
     */
    @Override
    public Xml_medicalv2res getMedicalres(Xml_medicalv2req req, String classNum) throws Exception {
        // 電子処方箋対応に係るリクエストはRequest_Number方式のみ。両方に設定がある場合はRequest_Numberを優先。
        req.getMedicalreq().setRequest_Number(classNum);
        String url = getOrcaApiUrl(OrcaApiUrl.MEDICALMODV2);
        URI uri = new UriBuilder().path(url).queryParam("class", classNum).build();
        return apiPostXml(uri, req, Xml_medicalv2res.class);
    }
    
    @Override
    public Xml_medicalv2csvres getMedicalres05(Xml_medicalv2req req) throws Exception {
        req.getMedicalreq().setRequest_Number("05");
        String url = getOrcaApiUrl(OrcaApiUrl.MEDICALMODV2);
        URI uri = new UriBuilder().path(url).queryParam("class", "05").build();
        return apiPostXml(uri, req, Xml_medicalv2csvres.class);
    }

    /**
     * 受付.（POST:/orca11/acceptmodv2）
     * https://www.orca.med.or.jp/receipt/tec/api/acceptmod.html
     * @param req Xml_acceptv2req
     * @return Xml_acceptv2res
     * @throws java.lang.Exception
     */
    @Override
    public Xml_acceptv2res getAcceptres(Xml_acceptv2req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.ACCEPTMODV2);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_acceptv2res.class);
    }

    /**
     * 指定された日付の受付一覧返却.（POST:/api01rv2/acceptlstv2?class=01）
     * https://www.orca.med.or.jp/receipt/tec/api/acceptancelst.html
     * @param req Xml_acceptlstv2req
     * @param classNum class=01(会計待ち対象), class=02(会計済み対象), class=03(全受付対象)
     * @return Xml_acceptlstv2res
     * @throws java.lang.Exception
     */
    @Override
    public Xml_acceptlstv2res getAcceptlstres(Xml_acceptlstv2req req, String classNum) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.ACCEPTLSTV2);
        URI uri = new UriBuilder().path(url).queryParam("class", classNum).build();
        return apiPostXml(uri, req, Xml_acceptlstv2res.class);
    }

    /**
     * 予約一覧.class=01(予約一覧取得)（POST:/api01rv2/appointlstv2?class=01）
     * https://www.orca.med.or.jp/receipt/tec/api/appointlst.html
     * @param req Xml_appointlstv2req
     * @return Xml_appointlstv2res
     * @throws java.lang.Exception
     */
    @Override
    public Xml_appointlstv2res getAppointlstres(Xml_appointlstv2req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.APPOINTLSTV2);
        URI uri = new UriBuilder().path(url).queryParam("class", "01").build();
        return apiPostXml(uri, req, Xml_appointlstv2res.class);
    }

    /**
     * 点数マスタ情報登録.（POST:/orca102/medicatonmodv2?class=01）
     * https://www.orca.med.or.jp/receipt/tec/api/medicatonmod.html
     * @param req Xml_medicationv2req
     * @param classNum class=01(登録処理), class=02(削除処理), class=03(終了日設定処理),
     * class=04(期間変更処理)
     * @return Xml_medicationv2res
     * @throws java.lang.Exception
     */
    @Override
    public Xml_medicationv2res getMedicationres(Xml_medicationv2req req, String classNum) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.MEDICATONMODV2);
        URI uri = new UriBuilder().path(url).queryParam("class", classNum).build();
        return apiPostXml(uri, req, Xml_medicationv2res.class);
    }

    /**
     * 患者番号一覧の取得.（POST:/api01rv2/patientlst1v2?class=01）
     * https://www.orca.med.or.jp/receipt/tec/api/patientidlist.html
     * @param req Xml_patientlst1v2req
     * @param classNum class=01(新規・更新対象)
     * ※患者番号テーブルの更新日・登録日が、開始日〜終了日の範囲内であれば対象とします。 class=02 (新規対象)
     * ※患者番号テーブルの登録日が、開始日〜終了日の範囲内であれば対象とします。期間内に新規登録した患者のみ対象となります。
     * @return Xml_patientlst1v2res
     * @throws java.lang.Exception
     */
    @Override
    public Xml_patientlst1v2res getPatientlst1res(Xml_patientlst1v2req req, String classNum) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.PATIENTLST1V2);
        URI uri = new UriBuilder().path(url).queryParam("class", classNum).build();
        return apiPostXml(uri, req, Xml_patientlst1v2res.class);
    }

    /**
     * 複数の患者情報取得.（POST:/api01rv2/patientlst2v2?class=01）
     * https://www.orca.med.or.jp/receipt/tec/api/patientlist.html
     * @param req Xml_patientlst2v2req
     * @return Xml_patientlst2v2res
     * @throws java.lang.Exception
     */
    @Override
    public Xml_patientlst2v2res getPatientlst2res(Xml_patientlst2v2req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.PATIENTLST2V2);
        URI uri = new UriBuilder().path(url).queryParam("class", "01").build();
        return apiPostXml(uri, req, Xml_patientlst2v2res.class);
    }

    /**
     * 患者情報取得 (氏名検索).（POST:/api01rv2/patientlst3v2?class=01）
     * https://www.orca.med.or.jp/receipt/tec/api/patientshimei.html
     * @param req Xml_patientlst3v2req
     * @return Xml_patientlst2v2res
     * @throws java.lang.Exception
     */
    @Override
    public Xml_patientlst2v2res getPatientlst3res(Xml_patientlst3v2req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.PATIENTLST3V2);
        URI uri = new UriBuilder().path(url).queryParam("class", "01").build();
        return apiPostXml(uri, req, Xml_patientlst2v2res.class);
    }

    /**
     * システム管理情報の取得.（POST:/api01rv2/system01lstv2?class=01）
     * https://www.orca.med.or.jp/receipt/tec/api/systemkanri.html
     * 01 : (システム管理に登録されている診療科コード)
     * 02 : (システム管理に登録されているドクターコード)
     * 03 : (システム管理に登録されているドクターコード以外の職員コード)
     * 04 : (医療機関基本情報)
     * 05 : (入金方法情報)
     * 06 : (診療内容情報)
     * 07 : (患者状態コメント情報)
     * @param req Xml_system01_managev2req
     * @return Xml_departmentv2re
     * @throws java.lang.Exception
     */
    @Override
    public Xml_departmentv2res getDepartmentres01(Xml_system01_managev2req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.SYSTEM01LSTV2);
        URI uri = new UriBuilder().path(url).queryParam("class", "01").build();
        return apiPostXml(uri, req, Xml_departmentv2res.class);
    }

    @Override
    public Xml_physicianv2res getPhysicianres02(Xml_system01_managev2req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.SYSTEM01LSTV2);
        URI uri = new UriBuilder().path(url).queryParam("class", "02").build();
        return apiPostXml(uri, req, Xml_physicianv2res.class);
    }

    @Override
    public Xml_physicianv2res getPhysicianres03(Xml_system01_managev2req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.SYSTEM01LSTV2);
        URI uri = new UriBuilder().path(url).queryParam("class", "03").build();
        return apiPostXml(uri, req, Xml_physicianv2res.class);
    }

    @Override
    public Xml_system1001v2res getSystem1001res04(Xml_system01_managev2req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.SYSTEM01LSTV2);
        URI uri = new UriBuilder().path(url).queryParam("class", "04").build();
        return apiPostXml(uri, req, Xml_system1001v2res.class);
    }
    
    @Override
    public Xml_incomev2res getIncomev2res05(Xml_system01_managev2req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.SYSTEM01LSTV2);
        URI uri = new UriBuilder().path(url).queryParam("class", "05").build();
        return apiPostXml(uri, req, Xml_incomev2res.class);
    }
    
    @Override
    public Xml_medicalinfv2res getMedicalinfv2res06(Xml_system01_managev2req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.SYSTEM01LSTV2);
        URI uri = new UriBuilder().path(url).queryParam("class", "06").build();
        return apiPostXml(uri, req, Xml_medicalinfv2res.class);
    }
    
    @Override
    public Xml_ptconditionv2res getPtconditionv2res07(Xml_system01_managev2req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.SYSTEM01LSTV2);
        URI uri = new UriBuilder().path(url).queryParam("class", "07").build();
        return apiPostXml(uri, req, Xml_ptconditionv2res.class);
    }

    /**
     * 診療情報の返却.（POST:/api01rv2/medicalgetv2?class=01）
     * https://www.orca.med.or.jp/receipt/tec/api/medicalinfo.html
     * @param req Xml_medicalgetv2req class=01(受診履歴一覧取得)※診療年月の受診履歴日の取得
     * class=02(診療行為剤内容詳細取得)※診療日付と診療科の診療行為内容の剤内容を取得
     * class=03(診療月診療コード情報取得)※診療年月の診療行為内容の診療コード内容を取得
     * class=04(診療区分別剤点数取得)(xml2のみ)※診療年月の剤点数を算定日・診療区分順に取得
     * @return Xml_medicalget01v2res, Xml_medicalget02v2res,
     * Xml_medicalget03v2res, Xml_medicalget04v2res
     * @throws java.lang.Exception
     */
    @Override
    public Xml_medicalget01v2res getMedicalget01res(Xml_medicalgetv2req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.MEDICALGETV2);
        URI uri = new UriBuilder().path(url).queryParam("class", "01").build();
        return apiPostXml(uri, req, Xml_medicalget01v2res.class);
    }

    @Override
    public Xml_medicalget02v2res getMedicalget02res(Xml_medicalgetv2req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.MEDICALGETV2);
        URI uri = new UriBuilder().path(url).queryParam("class", "02").build();
        return apiPostXml(uri, req, Xml_medicalget02v2res.class);
    }

    @Override
    public Xml_medicalget03v2res getMedicalget03res(Xml_medicalgetv2req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.MEDICALGETV2);
        URI uri = new UriBuilder().path(url).queryParam("class", "03").build();
        return apiPostXml(uri, req, Xml_medicalget03v2res.class);
    }

    @Override
    public Xml_medicalget04v2res getMedicalget04res(Xml_medicalgetv2req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.MEDICALGETV2);
        URI uri = new UriBuilder().path(url).queryParam("class", "04").build();
        return apiPostXml(uri, req, Xml_medicalget04v2res.class);
    }

    /**
     * 患者病名情報の取得.（POST:/api01rv2/diseasegetv2?class=01）
     * https://www.orca.med.or.jp/receipt/tec/api/disease.html
     * @param req Xml_disease_infov2req
     * @return Xml_disease_infov2res
     * @throws java.lang.Exception
     */
    @Override
    public Xml_disease_infov2res getDisease_infores(Xml_disease_infov2req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.DISEASEGETV2);
        URI uri = new UriBuilder().path(url).queryParam("class", "01").build();
        return apiPostXml(uri, req, Xml_disease_infov2res.class);
    }

    /**
     * 患者登録.（POST:/orca12/patientmodv2?class=01）
     * https://www.orca.med.or.jp/receipt/tec/api/patientmod.html
     * @param req Xml_patientmodv2req
     * @param classNum class=01(患者登録), class=02(患者情報更新), class=03(患者情報削除),
     * class=04(保険情報追加)
     * @return Xml_patientmodv2res
     * @throws java.lang.Exception
     */
    @Override
    public Xml_patientmodv2res getPatientmodres(Xml_patientmodv2req req, String classNum) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.PATIENTMODV2);
        URI uri = new UriBuilder().path(url).queryParam("class", classNum).build();
        return apiPostXml(uri, req, Xml_patientmodv2res.class);
    }

    /**
     * 患者予約情報.（POST:/api01rv2/appointlst2v2?class=01）
     * https://www.orca.med.or.jp/receipt/tec/api/appointlst2.html
     * @param req Xml_appointlst2v2req
     * @return Xml_appointlst2v2res
     * @throws java.lang.Exception
     */
    @Override
    public Xml_appointlst2v2res getAppointlst2res(Xml_appointlst2v2req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.APPOINTLST2V2);
        URI uri = new UriBuilder().path(url).queryParam("class", "01").build();
        return apiPostXml(uri, req, Xml_appointlst2v2res.class);
    }

    /**
     * 請求金額返却.（POST:/api01rv2/acsimulatev2?class=01）
     * https://www.orca.med.or.jp/receipt/tec/api/acsimulate.html
     * @param req Xml_acsimulatev2req
     * @return Xml_acsimulatev2res
     * @throws java.lang.Exception
     */
    @Override
    public Xml_acsimulatev2res getAcimulateres(Xml_acsimulatev2req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.ACSIMULATEV2);
        URI uri = new UriBuilder().path(url).queryParam("class", "01").build();
        return apiPostXml(uri, req, Xml_acsimulatev2res.class);
    }

    /**
     * 症状詳記.（POST:/orca25/subjectivesv2?class=01）
     * https://www.orca.med.or.jp/receipt/tec/api/subjectives.html
     * @param req Xml_subjectivesmodv2req
     * @param classNum class=01(症状詳記登録), class=02(症状詳記削除)
     * @return Xml_subjectivesmodv2res
     * @throws java.lang.Exception
     */
    @Override
    public Xml_subjectivesmodv2res getSubjectevesmodres(Xml_subjectivesmodv2req req, String classNum) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.SUBJECTIVESV2);
        URI uri = new UriBuilder().path(url).queryParam("class", classNum).build();
        return apiPostXml(uri, req, Xml_subjectivesmodv2res.class);
    }

    /**
     * 受診日指定による来院患者一覧.(01:来院日一覧/02:来院年月一覧)（POST:/api01rv2/visitptlstv2）
     * https://www.orca.med.or.jp/receipt/tec/api/visitpatient.html
     * @param req Xml_visitptlstv2req
     * @return Xml_visitptlst01v2res
     * @throws java.lang.Exception
     */
    @Override
    public Xml_visitptlst01v2res getVistptlst01res(Xml_visitptlstv2req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.VISITPTLSTV2);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_visitptlst01v2res.class);
    }

    @Override
    public Xml_visitptlst02v2res getVisitptlst02res(Xml_visitptlstv2req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.VISITPTLSTV2);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_visitptlst02v2res.class);
    }

    /**
     * 中途終了患者情報一覧.（POST:/api01rv2/tmedicalgetv2）
     * https://www.orca.med.or.jp/receipt/tec/api/medicaltemp.html
     * @param req Xml_tmedicalgetv2req
     * @return Xml_tmedicalgetv2res
     * @throws java.lang.Exception
     */
    @Override
    public Xml_tmedicalgetv2res getTmedicalgetres(Xml_tmedicalgetv2req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.TMEDICALGETV2);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_tmedicalgetv2res.class);
    }

    /**
     * 保険者一覧情報.（POST:/api01rv2/insprogetv2）
     * https://www.orca.med.or.jp/receipt/tec/api/insuranceinfo.html
     * @param req Xml_insprogetv2req
     * @return Xml_insprogetv2res
     * @throws java.lang.Exception
     */
    @Override
    public Xml_insprogetv2res getInsprogetres(Xml_insprogetv2req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.INSPROGETV2);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_insprogetv2res.class);
    }

    /**
     * 入院患者基本情報.（POST:/api01rv2/hsptinfv2）
     * https://www.orca.med.or.jp/receipt/tec/api/hosppatientinfo.html
     * @param req Xml_hsptinfv2req
     * @return Xml_hsptinfv2res
     * @throws java.lang.Exception
     */
    @Override
    public Xml_hsptinfv2res getHsptinfv2res(Xml_hsptinfv2req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.HSPTINFV2);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_hsptinfv2res.class);
    }

    /**
     * 収納情報返却.（POST:/api01rv2/incomeinfv2）
     * https://www.orca.med.or.jp/receipt/tec/api/shunou.html
     * @param req Xml_incomeinfv2req
     * @return Xml_incomeinfv2res
     * @throws java.lang.Exception
     */
    @Override
    public Xml_incomeinfv2res getIncomeinfv2res(Xml_incomeinfv2req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.INCOMEINFV2);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_incomeinfv2res.class);
    }

    /**
     * システム情報.（POST:/api01rv2/systeminfv2）
     * https://www.orca.med.or.jp/receipt/tec/api/systemstate.html
     * @param req Xml_systeminfv2req
     * @return Xml_systeminfv2res
     * @throws java.lang.Exception
     */
    @Override
    public Xml_systeminfv2res getSysteminfv2res(Xml_systeminfv2req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.SYSTEMINFV2);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_systeminfv2res.class);
    }

    /**
     * ユーザー管理情報.（POST:/orca101/manageusersv2）
     * https://www.orca.med.or.jp/receipt/tec/api/userkanri.html
     * @param req Xml_manageusersv2req
     * @return Xml_manageusersv2res
     * @throws java.lang.Exception
     */
    @Override
    public Xml_manageusersv2res getManageusersres(Xml_manageusersv2req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.MANAGEUSERSV2);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_manageusersv2res.class);
    }

    /**
     * セット登録.（POST:/orca21/medicalsetv2）
     * https://www.orca.med.or.jp/receipt/tec/api/setcode.html
     * @param req Xml_medicalsetv2req
     * @return Xml_medicalsetv2res
     * @throws java.lang.Exception
     */
    @Override
    public Xml_medicalsetv2res getMedicalsetles(Xml_medicalsetv2req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.MEDICALSETV2);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_medicalsetv2res.class);
    }

    /**
     * 全保険組合せ一覧取得.（POST:/api01rv2/patientlst6v2）
     * https://www.orca.med.or.jp/receipt/tec/api/insurancecombi.html
     * @param req Xml_patientlst6v2req
     * @return Xml_patientlst6v2res
     * @throws java.lang.Exception
     */
    @Override
    public Xml_patientlst6v2res getPatientlst6res(Xml_patientlst6v2req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.PATIENTLST6V2);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_patientlst6v2res.class);
    }

    /**
     * 患者病名登録２.（POST:/orca22/diseasev3）
     * https://www.orca.med.or.jp/receipt/tec/api/diseasemod2.html
     * @param req Xml_diseasev3req
     * @return Xml_diseasev3res
     * @throws java.lang.Exception
     */
    @Override
    public Xml_diseasev3res getDiseaseres(Xml_diseasev3req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.DISEASEV3);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_diseasev3res.class);
    }

    /**
     * PUSH通知一括取得.（POST:/api01rv2/pusheventgetv2）
     * https://www.orca.med.or.jp/receipt/tec/api/pusheventget.html
     * @param req Json_Pusheventgetv2req
     * @return PushResponse
     * @throws java.lang.Exception
     */
    @Override
    public PushResponse pushEventgetv2(Json_Pusheventgetv2req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.PUSHEVENTGETV2);
        URI uri = new UriBuilder().path(url).build();
        return apiPostJson(uri, req, PushResponse.class);
    }

    /**
     * マスタデータ最終更新日取得.（POST:/orca51/masterlastupdatev3）
     * https://www.orca.med.or.jp/receipt/tec/api/master_last_update.html
     * @param req Xml_masterlastupdatev3req
     * @return Xml_masterlastupdatev3res
     * @throws java.lang.Exception
     */
    @Override
    public Xml_masterlastupdatev3res getMasterlastupdatev3res(Xml_masterlastupdatev3req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.MASTERLASTUPDATEV3);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_masterlastupdatev3res.class);
    }

    /**
     * 基本情報取得.（POST:/api01rv2/system01dailyv2）
     * https://www.orca.med.or.jp/receipt/tec/api/system_daily.html
     * @param req Xml_system01_dailyv2req
     * @return Xml_system01_dailyv2res
     * @throws java.lang.Exception
     */
    @Override
    public Xml_system01_dailyv2res getSystem01_dailyres(Xml_system01_dailyv2req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.SYSTEM01DAILYV2);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_system01_dailyv2res.class);
    }

    /**
     * 患者メモ取得.（POST:/api01rv2/patientlst7v2）
     * https://www.orca.med.or.jp/receipt/tec/api/patient_memo_list.html
     * @param req Xml_patientlst7v2req
     * @return Xml_patientlst7v2res
     * @throws java.lang.Exception
     */
    @Override
    public Xml_patientlst7v2res getPatientlst7res(Xml_patientlst7v2req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.PATIENTLST7V2);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_patientlst7v2res.class);
    }

    /**
     * 初診算定日登録.（POST:/api21/medicalmodv23）
     * https://www.orca.med.or.jp/receipt/tec/api/first_calculation_date.html
     * @param req Xml_medicalv2req3
     * @return Xml_medicalv2res3
     * @throws java.lang.Exception
     */
    @Override
    public Xml_medicalv2res3 getMedicalv2res3(Xml_medicalv2req3 req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.MEDICALMODV23);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_medicalv2res3.class);
    }

    /**
     * 入院患者照会.（POST:/orca36/hsfindv3）
     * https://www.orca.med.or.jp/receipt/tec/api/hospfind.html
     * @param req Xml_hsfindv3req
     * @return Xml_hsfindv3res
     * @throws java.lang.Exception
     */
    @Override
    public Xml_hsfindv3res getHsfindv3res(Xml_hsfindv3req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.HSFINDV3);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_hsfindv3res.class);
    }

    /**
     * 薬剤併用禁忌チェック.（POST:/api01rv2/contraindicationcheckv2）
     * https://www.orca.med.or.jp/receipt/tec/api/contraindication_check.html
     * @param req Xml_contraindication_checkv2req
     * @return Xml_contraindication_checkv2res
     * @throws java.lang.Exception
     */
    @Override
    public Xml_contraindication_checkv2res getContraindication_checkres(Xml_contraindication_checkv2req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.CONTRAINDICATIONCHECKV2);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_contraindication_checkv2res.class);
    }

    /**
     * 保険・公費一覧取得.（POST:/api01rv2/insuranceinf1v2）
     * https://www.orca.med.or.jp/receipt/tec/api/insurance_list.html
     * @param req Xml_insuranceinf1v2req
     * @return Xml_insuranceinf1v2res
     * @throws java.lang.Exception
     */
    @Override
    public Xml_insuranceinf1v2res getInsuranceinfres(Xml_insuranceinf1v2req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.INSURANCEINF1V2);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_insuranceinf1v2res.class);
    }

    /**
     * 症状詳記情報取得.（POST:/api01rv2/subjectiveslstv2）
     * https://www.orca.med.or.jp/receipt/tec/api/subjectiveslst.html
     * @param req Xml_subjectiveslstv2req
     * @return Xml_subjectiveslstv2res
     * @throws java.lang.Exception
     */
    @Override
    public Xml_subjectiveslstv2res getSubjectiveslstres(Xml_subjectiveslstv2req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.SUBJECTIVESLSTV2);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_subjectiveslstv2res.class);
    }

    /**
     * 旧姓履歴情報取得.（POST:/api01rv2/patientlst8v2）
     * https://www.orca.med.or.jp/receipt/tec/api/kyuseirireki.html
     * @param req Xml_patientlst8v2req
     * @return Xml_patientlst8v2res
     * @throws java.lang.Exception
     */
    @Override
    public Xml_patientlst8v2res getPatientlst8res(Xml_patientlst8v2req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.PATIENTLST8V2);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_patientlst8v2res.class);
    }
    
    /**
     * API 入力・診療コード内容取得.（POST : /api01rv2/medicationgetv2）
     * https://www.orca.med.or.jp/receipt/tec/api/medicationgetv2.html
     * @param req Xml_medicationgetv2req
     * @return Xml_medicationgetv2res
     * @throws java.lang.Exception
     */
    @Override
    public Xml_medicationgetv2res getMedicationgetv2(Xml_medicationgetv2req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.MEDICATIONGETV2);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_medicationgetv2res.class);
    }
    
    /**
     * API患者メモ登録（POST:/orca06/patient_memomodv2）
     * https://www.orca.med.or.jp/receipt/tec/api/patientmemomodv2.html
     * @param req Xml_patient_memomodv2req
     * @return Xml_patient_memomodv2res
     * @throws Exception 
     */
    @Override
    public Xml_patient_memomodv2res getPatientMemomodv2Res(Xml_patient_memomodv2req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.PATIENTMEMOMODV2);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_patient_memomodv2res.class);
    }
    
//==============================================================================
    /**
     * マスタ取得API（POST:/orca51/masterexportv3）
     * https://apic.orcamo.co.jp/api-council/members/standards/?haori_master_export
     * @param req Xml_master_exportv3req
     * @return Xml_master_exportv3res
     * @throws Exception
     */
    @Override
    public Xml_master_exportv3res getMaster_exportv3res(Xml_master_exportv3req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.MASTEREXPORTV3);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_master_exportv3res.class);
    }

    /**
     * 病名マスタ一括取得（POST:/orca51/diseasemasterlstv3）
     * https://apic.orcamo.co.jp/api-council/members/standards/?haori_disease_masterlst
     * @param req Xml_disease_masterlstv3req
     * @return Xml_disease_masterlstv3res
     * @throws Exception
     */
    @Override
    public Xml_disease_masterlstv3res getDisease_masterlstv3res(Xml_disease_masterlstv3req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.DISEASEMASTERLSTV3);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_disease_masterlstv3res.class);
    }

    /**
     * 点数マスタ一括取得（POST:/orca51/medicationmasterlstv3）
     * https://apic.orcamo.co.jp/api-council/members/standards/?haori_medication_masterlst
     * @param req Xml_medication_masterlstv3req
     * @return Xml_medication_masterlstv3res
     * @throws Exception
     */
    @Override
    public Xml_medication_masterlstv3res getMedication_masterlstv3res(Xml_medication_masterlstv3req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.MEDICATIONMASTERLSTV3);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_medication_masterlstv3res.class);
    }

    /**
     * レセ電データ取得(一括)（POST:/orca44/receiptdatamakev3）
     * https://apic.orcamo.co.jp/api-council/members/standards/?haori_receiptdata
     * @param req Xml_receiptdata_makev3req
     * @return Xml_receiptdata_makev3res
     * @throws Exception
     */
    @Override
    public Xml_receiptdata_makev3res getReceiptdata_makev3res(Xml_receiptdata_makev3req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.RECEIPTDATAMAKEV3);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_receiptdata_makev3res.class);
    }

    /**
     * 資格確認薬剤情報　取得 (POST:/api01rv2/onlinedruggetv2)
     * https://apic.orcamo.co.jp/api-council/members/standards/?online-l
     * @param req Xml_onlinedruggetv2req
     * @return Xml_onlinedruggetv2res
     * @throws Exception
     */
    @Override
    public Xml_onlinedruggetv2res getOnlinedruggetv2res(Xml_onlinedruggetv2req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.ONLINEDRUGGETV2);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_onlinedruggetv2res.class);
    }

    /**
     * 資格確認特定検診情報　取得(POST:/api01rv2/onlinespecgetv2)
     * https://apic.orcamo.co.jp/api-council/members/standards/?online-l
     * @param req Xml_onlinespecgetv2req
     * @return Xml_onlinespecgetv2res
     * @throws Exception
     */
    @Override
    public Xml_onlinespecgetv2res getOnlinespecgetv2res(Xml_onlinespecgetv2req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.ONLINESPECGETV2);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_onlinespecgetv2res.class);
    }

    /**
     * 資格確認診療情報　取得(POST:/api01rv2/onlinemedgetv2)
     * https://apic.orcamo.co.jp/api-council/members/standards/?online-l
     * @param req Xml_onlinemedgetv2req 01:一覧取得, 02:詳細取得
     * @return xml (Xml_onlinemedgetv2res/Xml_onlinemedgetv2res2/Xml_onlinemedgetv2res3)
     * @throws Exception 
     */
    @Override
    public Xml_onlinemedgetv2res getOnlinemedgetv2res01(Xml_onlinemedgetv2req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.ONLINEMEDGETV2);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_onlinemedgetv2res.class);
    }
    
    @Override
    public Xml_onlinemedgetv2res3[] getOnlinemedgetv2res02(Xml_onlinemedgetv2req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.ONLINEMEDGETV2);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_onlinemedgetv2res3[].class);
    }

    /**
     * 患者基本情報新規登録API(POST:/orca12/patientmodv31)
     * https://apic.orcamo.co.jp/api-council/members/standards/?haori_patientmod#api1
     * @param req Xml_patientmodv3req1
     * @return Xml_patientmodv3res1
     * @throws Exception 
     */
    @Override
    public Xml_patientmodv3res1 getPatientmodv3res1(Xml_patientmodv3req1 req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.PATIENTMODV31);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_patientmodv3res1.class);
    }

    /**
     * 患者保険・公費情報登録・更新・削除API(POST:/orca12/patientmodv32)
     * https://apic.orcamo.co.jp/api-council/members/standards/?haori_patientmod#api2
     * @param req Xml_patientmodv3req2
     * @return Xml_patientmodv3res2
     * @throws Exception 
     */
    @Override
    public Xml_patientmodv3res2 getPatientmodv3res2(Xml_patientmodv3req2 req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.PATIENTMODV32);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_patientmodv3res2.class);
    }

    /**
     * 患者保険情報(労災、自賠)登録処理API(POST:/orca12/patientmodv33)
     * https://apic.orcamo.co.jp/api-council/members/standards/?haori_patientmod#api3
     * @param req Xml_patientmodv3req3
     * @return Xml_patientmodv3res3
     * @throws Exception 
     */
    @Override
    public Xml_patientmodv3res3 getPatientmodv3res3(Xml_patientmodv3req3 req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.PATIENTMODV33);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_patientmodv3res3.class);
    }

    /**
     * 患者低所得情報登録API(POST:/orca12/patientmodv34)
     * https://apic.orcamo.co.jp/api-council/members/standards/?haori_patientmod#api4
     * @param req Xml_patientmodv3req4
     * @return Xml_patientmodv3res4
     * @throws Exception 
     */
    @Override
    public Xml_patientmodv3res4 getPatientmodv3res4(Xml_patientmodv3req4 req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.PATIENTMODV34);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_patientmodv3res4.class);
    }

    /**
     * 患者公費負担額情報登録処理API (POST:/orca12/patientmodv35)
     * https://apic.orcamo.co.jp/api-council/members/standards/?haori_patientmod#api5
     * @param req Xml_patientmodv3req5
     * @return Xml_patientmodv3res5
     * @throws Exception 
     */
    @Override
    public Xml_patientmodv3res5 getPatientmodv3res5(Xml_patientmodv3res5 req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.PATIENTMODV35);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_patientmodv3res5.class);
    }

    /**
     * 介護情報登録処理API(POST:/orca12/patientmodv36)
     * https://apic.orcamo.co.jp/api-council/members/standards/?haori_patientmod#api6
     * @param req Xml_patientmodv3req6
     * @return Xml_patientmodv3res6
     * @throws Exception 
     */
    @Override
    public Xml_patientmodv3res6 getPatientmodv3res6(Xml_patientmodv3res6 req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.PATIENTMODV36);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_patientmodv3res6.class);
    }

    /**
     * 患者禁忌薬剤登録API (POST:/orca12/patientmodv37)
     * https://apic.orcamo.co.jp/api-council/members/standards/?haori_patientmod#api7
     * @param req Xml_patientmodv3req7
     * @return Xml_patientmodv3res7
     * @throws Exception 
     */
    @Override
    public Xml_patientmodv3res7 getPatientmodv3res7(Xml_patientmodv3res7 req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.PATIENTMODV37);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_patientmodv3res7.class);
    }

    /**
     * 検索指示・結果返却・照会終了API（POST:/orca13/findv3）
     * https://apic.orcamo.co.jp/api-council/members/standards/?haori_find#api1
     * @param req Xml_findv3req
     * @return Xml_findinfv3res
     * @throws Exception 
     */
    @Override
    public Xml_findv3res getFindv3res(Xml_findv3req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.FINDV3);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_findv3res.class);
    }

    /**
     * 印刷指示・結果取得API (POST:/orca13/foundv3)
     * https://apic.orcamo.co.jp/api-council/members/standards/?haori_find#api3
     * @param req Xml_foundv3req
     * @return Xml_foundv3res
     * @throws Exception 
     */
    @Override
    public Xml_foundv3res getFoundv3res(Xml_foundv3req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.FOUNDV3);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_foundv3res.class);
    }

    /**
     * 照会検索項目情報取得API（POST:/orca13/findinfv3）
     * https://apic.orcamo.co.jp/api-council/members/standards/?haori_find#api6
     * @param req Xml_findinfv3req
     * @return Xml_findinfv3res
     * @throws Exception 
     */
    @Override
    public Xml_findinfv3res getFindinfv3res(Xml_findinfv3req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.FINDINFV3);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_findinfv3res.class);
    }

    /**
     * 診察料返却API（初回接続）（POST:/api21/medicalmodv31）
     * https://apic.orcamo.co.jp/api-council/members/standards/?haori_medicalmod#api1
     * @param req Xml_medicalv3req1
     * @return Xml_medicalv3res1
     * @throws Exception 
     */
    @Override
    public Xml_medicalv3res1 getMedicalv3res1(Xml_medicalv3req1 req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.MEDICALMODV31);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_medicalv3res1.class);
    }

    /**
     * 診療内容基本チェック・診療確認API（POST:/api21/medicalmodv32）
     * https://apic.orcamo.co.jp/api-council/members/standards/?haori_medicalmod#api2
     * https://apic.orcamo.co.jp/api-council/members/standards/?haori_medicalmod#api3
     * @param req Xml_medicalv3req2
     * @return Xml_medicalv3res2
     * @throws Exception 
     */
    @Override
    public Xml_medicalv3res2 getMedicalv3res2(Xml_medicalv3req2 req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.MEDICALMODV32);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_medicalv3res2.class);
    }

    /**
     * 診療確認・請求確認・診療登録API（POST:/api21/medicalmodv33）
     * https://apic.orcamo.co.jp/api-council/members/standards/?haori_medicalmod#api4
     * https://apic.orcamo.co.jp/api-council/members/standards/?haori_medicalmod#api5
     * @param req Xml_medicalv3req3
     * @return Xml_medicalv3res3
     * @throws Exception 
     */
    @Override
    public Xml_medicalv3res3 getMedicalv3res3(Xml_medicalv3req3 req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.MEDICALMODV33);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_medicalv3res3.class);
    }

    /**
     * 診療行為削除・訂正処理（POST:/api21/medicalmodv34）
     * https://apic.orcamo.co.jp/api-council/members/standards/?haori_medicalmod#api6
     * https://apic.orcamo.co.jp/api-council/members/standards/?haori_medicalmod#api7
     * @param req Xml_medicalv3req4
     * @return Xml_medicalv3res4
     * @throws Exception 
     */
    @Override
    public Xml_medicalv3res4 getMedicalv3res4(Xml_medicalv3req4 req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.MEDICALMODV34);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_medicalv3res4.class);
    }

    /**
     * リハビリコメント登録API (POST:/api21/medicalmodv35)
     * https://apic.orcamo.co.jp/api-council/members/standards/?haori_medicalmod#api8
     * @param req Xml_medicalv3req5
     * @return Xml_medicalv3res5
     * @throws Exception 
     */
    @Override
    public Xml_medicalv3res5 getMedicalv3res5(Xml_medicalv3req5 req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.MEDICALMODV35);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_medicalv3res5.class);
    }

    /**
     * 保険履歴情報一括変更API (POST:/api21/medicalmodv36)
     * https://apic.orcamo.co.jp/api-council/members/standards/?haori_kaikeishoukai#api1
     * @param req Xml_medicalv3req6
     * @return Xml_medicalv3res6
     * @throws Exception 
     */
    @Override
    public Xml_medicalv3res6 getMedicalv3res6(Xml_medicalv3req6 req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.MEDICALMODV36);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_medicalv3res6.class);
    }

    /**
     * 排他制御解除（POST:/api21/medicalmodv37）
     * https://apic.orcamo.co.jp/api-council/members/standards/?haori_lockdel#api1
     * @param req Xml_medicalv3req7
     * @return Xml_medicalv3res7
     * @throws Exception 
     */
    @Override
    public Xml_medicalv3res7 getMedicalv3res7(Xml_medicalv3req7 req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.MEDICALMODV37);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_medicalv3res7.class);
    }

    /**
     * 請求一覧・確認API（POST:/orca23/incomev3）
     * https://apic.orcamo.co.jp/api-council/members/standards/?haori_shunou#api1
     * @param req Xml_incomev3req01
     * @return Xml_incomev3res01
     * @throws Exception 
     */
    @Override
    public Xml_incomev3res01 getIncovev3res1(Xml_incomev3req01 req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.INCOMEV3);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_incomev3res01.class);
    }

    /**
     * 入金・返金更新、印刷処理API（POST:/orca23/incomev3）
     * https://apic.orcamo.co.jp/api-council/members/standards/?haori_shunou#api3
     * @param req Xml_incomev3req02
     * @return Xml_incomev3res02
     * @throws Exception 
     */
    @Override
    public Xml_incomev3res02 getIncovev3res2(Xml_incomev3req02 req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.INCOMEV3);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_incomev3res02.class);
    }

    /**
     * 終了リクエスト（POST:/orca23/incomev3） Request_Number=99
     * https://apic.orcamo.co.jp/api-council/members/standards/?haori_shunou#api13
     * @param req Xml_incomev3req
     * @return Xml_incomev3res03 ?
     * @throws Exception 
     */
    @Override
    public Xml_incomev3res03 getIncovev3res3(Xml_incomev3req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.INCOMEV3);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_incomev3res03.class);
    }

    /**
     * データチェックAPI(POST:/orca41/datacheckv3)
     * https://apic.orcamo.co.jp/api-council/members/standards/?haori_data_check#api1
     * @param req Xml_data_checkv3req
     * @return Xml_data_checkv3res
     * @throws Exception 
     */
    @Override
    public Xml_data_checkv3res getDataCheckv3res(Xml_data_checkv3req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.DATACHECKV3);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_data_checkv3res.class);
    }

    /**
     * 作成指示・作成確認API（POST:/orca42/receiptmakev3）
     * https://apic.orcamo.co.jp/api-council/members/standards/?haori_receipt#api1
     * @param req Xml_receipt_makev3req
     * @return Xml_receipt_makev3res
     * @throws Exception 
     */
    @Override
    public Xml_receipt_makev3res getReceiptMakev3res(Xml_receipt_makev3req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.RECEIPTMAKEV3);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_receipt_makev3res.class);
    }

    /**
     * 印刷指示・印刷結果確認API（POST:/orca42/receiptprintv3）
     * https://apic.orcamo.co.jp/api-council/members/standards/?haori_receipt#api3
     * @param req Xml_receipt_printv3req
     * @return Xml_receipt_printv3res
     * @throws Exception 
     */
    @Override
    public Xml_receipt_printv3res getReceiptPrintv3res(Xml_receipt_printv3req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.RECEIPTPRINTV3);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_receipt_printv3res.class);
    }

    /**
     * 未請求一覧取得・未請求(解除)指示API (POST:/orca42/unclaimedv3)
     * https://apic.orcamo.co.jp/api-council/members/standards/?haori_receipt#api5
     * @param req Xml_unclaimedv3req
     * @return Xml_unclaimedv3res
     * @throws Exception 
     */
    @Override
    public Xml_unclaimedv3res getUnclaimedv3res(Xml_unclaimedv3req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.UNCLAIMEDV3);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_unclaimedv3res.class);
    }

    /**
     * 請求管理（POST:/orca43/claimedmanagementv3）
     * https://apic.orcamo.co.jp/api-council/members/standards/?haori_claimed_management
     * @param req Xml_claimed_managementv3req
     * @return Xml_claimed_managementv3res
     * @throws Exception 
     */
    @Override
    public Xml_claimed_managementv3res getClaimedManagementv3res(Xml_claimed_managementv3req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.CLAIMEDMANAGEMENTV3);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_claimed_managementv3res.class);
    }

    /**
     * 日次(月次)統計実施処理（POST:/orca51/statisticsformv3）
     * https://apic.orcamo.co.jp/api-council/members/standards/?haori_statistics_form#api1
     * @param req Xml_statistics_formv3req
     * @return Xml_statistics_formv3res
     * @throws Exception 
     */
    @Override
    public Xml_statistics_formv3res getStatisticsFormv3res(Xml_statistics_formv3req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.STATISTICSFORMV3);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_statistics_formv3res.class);
    }

    /**
     * CSVデータ出力API（POST:/orca07/statisticsdatav3）
     * https://apic.orcamo.co.jp/api-council/members/standards/?haori_statistics_form#api2
     * @param req Xml_statistics_datav3req
     * @return Xml_statistics_datav3res
     * @throws Exception 
     */
    @Override
    public Xml_statistics_datav3res getStatisticsDatav3res(Xml_statistics_datav3req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.STATISTICSDATAV3);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_statistics_datav3res.class);
    }

    /**
     * 患者基本情報一括取得（POST:/orca51/patientbasisallv3）
     * https://apic.orcamo.co.jp/api-council/members/standards/?haori_patient_basis_all
     * @param req Xml_patient_basis_allv3req
     * @return Xml_patient_basis_allv3res
     * @throws Exception 
     */
    @Override
    public Xml_patient_basis_allv3res getPatientBasisAllv3res(Xml_patient_basis_allv3req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.PATIENTBASISALLV3);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_patient_basis_allv3res.class);
    }

    /**
     * 患者病名情報一括取得（POST:/orca51/patientdiseaseallv3）
     * https://apic.orcamo.co.jp/api-council/members/standards/?haori_patient_disease_all
     * @param req Xml_patient_disease_allv3req
     * @return Xml_patient_disease_allv3res
     * @throws Exception 
     */
    @Override
    public Xml_patient_disease_allv3res getPatientDiseaseAllv3res(Xml_patient_disease_allv3req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.PATIENTDISEASEALLV3);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_patient_disease_allv3res.class);
    }

    /**
     * 患者診療情報一括取得（POST:/orca51/patientmedicalallv3）
     * https://apic.orcamo.co.jp/api-council/members/standards/?haori_patient_medical_all
     * @param req Xml_patient_medical_allv3req
     * @return Xml_patient_medical_allv3res
     * @throws Exception 
     */
    @Override
    public Xml_patient_medical_allv3res getPatientMedicalAllv3res(Xml_patient_medical_allv3req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.PATIENTMEDICALALLV3);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_patient_medical_allv3res.class);
    }

    /**
     * 住所マスタ取得（POST:/orca51/addressmasterlstv3）
     * https://apic.orcamo.co.jp/api-council/members/standards/?haori_address_masterlst
     * @param req Xml_address_masterlstv3req
     * @return Xml_address_masterlstv3res
     * @throws Exception 
     */
    @Override
    public Xml_address_masterlstv3res getAddressMasterlstv3(Xml_address_masterlstv3req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.ADDRESSMASTERLSTV3);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_address_masterlstv3res.class);
    }

    /**
     * 入院診療データ一括登録(日次統計)（POST:/orca51/tempmedicaladdv3）
     * https://apic.orcamo.co.jp/api-council/members/standards/?haori_temp_medical_add
     * @param req Xml_temp_medical_addv3req
     * @return Xml_temp_medical_addv3res
     * @throws Exception 
     */
    @Override
    public Xml_temp_medical_addv3res getTempMedicalAddv3res(Xml_temp_medical_addv3req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.TEMPMEDICALADDV3);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_temp_medical_addv3res.class);
    }

    /**
     * ジョブ管理情報削除（POST:/orca02/jobmanagev3）
     * https://apic.orcamo.co.jp/api-council/members/standards/?haori_job_manage
     * @param req Xml_job_managev3req
     * @return Xml_job_managev3res
     * @throws Exception 
     */
    @Override
    public Xml_job_managev3res getJobManagev3res(Xml_job_managev3req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.JOBMANAGEV3);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_job_managev3res.class);
    }

    /**
     * 再印刷（POST:/orca01/reprintv3）
     * https://apic.orcamo.co.jp/api-council/members/standards/?haori_reprint
     * @param req Xml_reprintv3req
     * @return Xml_reprintv3res
     * @throws Exception 
     */
    @Override
    public Xml_reprintv3res getReprintv3res(Xml_reprintv3req req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.REPRINTV3);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_reprintv3res.class);
    }

    /**
     * 入院患者決定API（初回接続）（POST:/api21/medicalmodav31）
     * https://apic.orcamo.co.jp/api-council/members/standards/?haori_medicalmod_admit
     * @param req Xml_medicalav3req1
     * @return Xml_medicalav3res1
     * @throws Exception 
     */
    @Override
    public Xml_medicalav3res1 getMedicalav3res1(Xml_medicalav3req1 req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.MEDICALMODAV31);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_medicalav3res1.class);
    }

    /**
     * 診療内容基本チェックAPI（POST:/api21/medicalmodav32）
     * https://apic.orcamo.co.jp/api-council/members/standards/?haori_medicalmod_admit
     * @param req Xml_medicalav3req2
     * @return Xml_medicalav3res2
     * @throws Exception 
     */
    @Override
    public Xml_medicalav3res2 getMedicalav3res2(Xml_medicalav3req2 req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.MEDICALMODAV32);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_medicalav3res2.class);
    }

    /**
     * 診療確認・登録確認API（POST:/api21/medicalmodav33）
     * https://apic.orcamo.co.jp/api-council/members/standards/?haori_medicalmod_admit
     * @param req Xml_medicalav3req3
     * @return Xml_medicalav3res3
     * @throws Exception 
     */
    @Override
    public Xml_medicalav3res3 getMedicalav3res3(Xml_medicalav3req3 req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.MEDICALMODAV33);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_medicalav3res3.class);
    }

    /**
     * 診療行為削除(訂正)処理（POST:/api21/medicalmodav34）
     * https://apic.orcamo.co.jp/api-council/members/standards/?haori_medicalmod_admit
     * @param req Xml_medicalav3req4
     * @return Xml_medicalav3res4
     * @throws Exception 
     */
    @Override
    public Xml_medicalav3res4 getMedicalav3res4(Xml_medicalav3req4 req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.MEDICALMODAV34);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_medicalav3res4.class);
    }

    /**
     * 入院調剤料変更（POST:/api21/medicalmodav35）
     * https://apic.orcamo.co.jp/api-council/members/standards/?haori_ad_dispensing
     * @param req Xml_medicalav3req5
     * @return Xml_medicalav3res5
     * @throws Exception 
     */
    @Override
    public Xml_medicalav3res5 getMedicalav3res5(Xml_medicalav3req5 req) throws Exception {
        String url = getOrcaApiUrl(OrcaApiUrl.MEDICALMODAV35);
        URI uri = new UriBuilder().path(url).build();
        return apiPostXml(uri, req, Xml_medicalav3res5.class);
    }

    /**
     * 大容量API（GET:/blobapi/dataId）
     * https://apic.orcamo.co.jp/api-council/members/standards/?haori
     * @param dataId
     * @return InputStream
     * @throws Exception
     */
    @Override
    public InputStream getBlobStream(String dataId) throws Exception {
        String url = getOrcaApiUrl("/blobapi/" + dataId);
        URI uri = new UriBuilder().path(url).build();
        return apiGetBlob(uri);
    }

    /**
     * Orca Api の URL にホスト名などを加えて URI を作る.
     *
     * @param url OrcaApi URL
     * @return URI
     */
    private String getOrcaApiUrl(String url) {
        return hostData.getApiUrl() + url;
    }

    /**
     * Orca に Request を POST して Response を得る.
     *
     * @param url URL
     * @param req Request
     * @return Response
     */
    private <E> E apiPostXml(URI uri, Object req, Class<E> clazz) throws Exception {

        try (SimpleHttpClient.Response response = client.newRequest()
                .uri(uri)
                .request(SimpleHttpClient.APPLICATION_XML)
                .content(SimpleHttpClient.APPLICATION_XML)
                .post(os -> OrcaXml2.marshal(req, os))) {

            try (InputStream is = response.body(InputStream.class)) {
                return OrcaXml2.unmarshal(is, clazz);
            }
        }

    }

    private String apiPostXml(URI uri, Object req) throws Exception {

        try (SimpleHttpClient.Response response = client.newRequest()
                .uri(uri)
                .request(SimpleHttpClient.APPLICATION_XML)
                .content(SimpleHttpClient.APPLICATION_XML)
                .post(os -> OrcaXml2.marshal(req, os))) {

            return response.body(String.class);
        }

    }

    private <E> E apiPostJson(URI uri, Object req, Class<E> clazz) throws Exception {

        try (SimpleHttpClient.Response response = client.newRequest()
                .uri(uri)
                .request(SimpleHttpClient.APPLICATION_JSON)
                .content(SimpleHttpClient.APPLICATION_JSON)
                .post(os -> JsonConverter.toJson(req, os))) {

            try (InputStream is = response.body(InputStream.class)) {
                return JsonConverter.fromJson(is, clazz);
            }
        }

    }

    private String apiPostJson(URI uri, Object req) throws Exception {

        try (SimpleHttpClient.Response response = client.newRequest()
                .uri(uri)
                .request(SimpleHttpClient.APPLICATION_JSON)
                .content(SimpleHttpClient.APPLICATION_JSON)
                .post(os -> JsonConverter.toJson(req, os))) {

            return response.body(String.class);
        }

    }

    /**
     * Orca から GET で Response を得る.
     *
     * @param url URL
     * @return Response
     */
    private <E> E apiGetXml(URI uri, Class<E> clazz) throws Exception {

        try (SimpleHttpClient.Response response = client.newRequest()
                .uri(uri)
                .request(SimpleHttpClient.APPLICATION_XML)
                .get()) {

            response.checkHttpStatus();

            try (InputStream is = response.body(InputStream.class)) {
                return OrcaXml2.unmarshal(is, clazz);
            }
        }

    }

    private String apiGetXml(URI uri) throws Exception {

        try (SimpleHttpClient.Response response = client.newRequest()
                .uri(uri)
                .request(SimpleHttpClient.APPLICATION_XML)
                .get()) {

            response.checkHttpStatus();

            return response.body(String.class);
        }
    }

    private InputStream apiGetBlob(URI uri) throws Exception {

        SimpleHttpClient.Response response = client.newRequest()
                .uri(uri)
                .request(SimpleHttpClient.APPLICATION_OCTET_STREAM)
                .get();

        response.checkHttpStatus();

        return response.body(InputStream.class);
    }

}
