      *****************************************************************2
      * COPYBOOK GENERATED ON 2024-06-21
      * FOR: Web5HCCSPrv
      ******************************************************************
      *    Basit Log
      * Date        Issue    Description/Feature               Author
      * ----------  -------  --------------------------------  ---------
      * 02/28/2025 ASP67712  Add custom text placeholder       JFAUSTO
      ******************************************************************

      ------------------------------------------------------------------
      --  META TAGS
      *@@META GLOBAL : SERVICE : HM.
      *@@META LS-API-View-Ar : EXCLUDE : EXCLUDE.
      *@@META LS-API-View-1  : EXCLUDE : EXCLUDE.
      *@@META HCCSPlanData-Ar  : EXCLUDE : EXCLUDE.
      *@@META LS-API-View-2  : EXCLUDE : EXCLUDE.
      *@@META DtlFld-Ar  : EXCLUDE : EXCLUDE.
      *@@META LS-API-View-3  : EXCLUDE : EXCLUDE.
      *@@MATCHLENGTH LS-API-View-Ar : O6557082-Structure.
      
-@IfDef GENXML

--#HasbroCodeGenStart
--#JavaProperty    subServiceName=HMHCCSDATAAPI subServiceVersion=1 
--#JavaProperty    domain=healthcareCostSummaryGET 
--#JavaProperty    tbaProject=healthguidance-tba-service
--#JavaProperty    foc=7419 focVersion=2 helperVersion=0
--#JavaProperty    marshallerVersion=v2

--#Set Request
     	------------------------------------------------------------------
      	--  Input Structure.
      	------------------------------------------------------------------
      ------------------------------------------------------------------
        01  I6557082-Structure.
           03  I6557082-EfDt
                              @DATE    :         :02:P.
           03  I6557082-Filler-1-Ct
                              @OTPTFILLCT:OTPTFILLCT:01:P .
      ------------------------------------------------------------------
      --  THIS WILL NOT COMPILE
      ------------------------------------------------------------------

--#Set Response  
      ------------------------------------------------------------------
      --  Output Structure.
      ------------------------------------------------------------------ 

       01  O6557082-Structure.
           03  O6557082-Er-Dspl-Cd-Tx
                               @TEXT      :TEXT60    :01:P.
           03  O6557082-Vsn-Dspl-Cd-Tx
                               @TEXT      :TEXT60    :01:P.
           03  O6557082-HCSA-Dspl-Cd-Tx
                               @TEXT      :TEXT60    :01:P.
           03  O6557082-Hstr-Dspl-Cd-Tx
                               @TEXT      :TEXT60    :01:P.
           03  O6557082-HCCSPlanDataAr-Ct
                               @COUNTER   :UCOUNT40  :01:P.
      --++++++++++++++++Begin Code to Add++++++++++++++++++++++++++++++  --67712
           03  O6557082-Skip-Ct                                          --67712
                              @COUNTER   :UCOUNT40  :01:P.               --67712
           03  O6557082-CstmText-Ar-Ct                                   --67712
                              @COUNTER   :UCOUNT40  :01:P.               --67712
      ------------------------------------------------------------------ --67712
      --  O6557082-CstmText-Ar == customText Array                       --67712
      ------------------------------------------------------------------ --67712
           03  O6557082-CstmTextAPI-Ar                                   --67712
                          Occurs 0 to 10 Times                           --67712
                          Depending on O6557082-CstmText-Ar-Ct           --67712
                          INDEXED BY O6557082-CstmTextAPI-Ar-Indx.       --67712
               05  O6557082-Cstm-Text-Id                                 --67712
                               @INTERNALID:INTERNALID:01:P.              --67712
               05  O6557082-Cstm-Vl-Tx                                   --67712
                               @TEXT      :TEXT30    :01:P.              --67712
               05  O6557082-Filler-5-Ct                                  --67712
                               @OTPTFILLCT:OTPTFILLCT:01:P.              --67712
      --++++++++++++++++End Code to Add++++++++++++++++++++++++++++++++  --67712
           03  O6557082-Filler-2-Ct
                               @OTPTFILLCT:OTPTFILLCT:01:P .
           03  O6557082-HCCSPlanDataAPI-Ar
                             OCCURS 0 TO 10 TIMES
                             DEPENDING ON O6557082-HCCSPlanDataAr-Ct
                             INDEXED BY O6557082-HCCSPlanDataAPI-Ar-Indx.

               05  O6557082-Plan-Id
                               @SETID   :SETIDU   :01:P.
               05  O6557082-No-Cv-Opt-Cd
                               @YNCODE  :         :01:P.
               05  O6557082-HcCvBnftTypeCd-Tx
                               @TEXT      :TEXT60    :01:P.
               05  O6557082-Carr-Cd
                               @CODE    :CODE6    :01:P.
               05  O6557082-Carr-Prcs-Nm
                               @TEXT    :TEXT50    :01:P.
               05  O6557082-Prfd-Vndr-Cd
                               @YNCODE  :         :01:P.
               05  O6557082-Plan-SSO-Vl-Tx
                               @TEXT    :TEXT60    :01:P.
               05  O6557082-Plan-Web-URL-Tx
                               @TEXT    :TEXT200    :01:P.
               05  O6557082-Plan-Ftnt-1-Cd
                               @TEXT      :TEXT60    :01:P.
               05  O6557082-Your-Plan-Pr-At
                               @AMOUNT-L :AMOUNT-L  :01:4.
               05  O6557082-Plan-Pr-Dspl-Cd-Tx
                               @TEXT      :TEXT60    :01:P.
               05  O6557082-Your-Pr-Ftnt-1-Cd
                               @TEXT      :TEXT60    :01:P.
               05  O6557082-OOP-Dspl-Cd-Tx
                               @TEXT      :TEXT60    :01:P.
               05  O6557082-OOP-Ftnt-1-Cd
                               @TEXT      :TEXT60    :01:P.
               05  O6557082-As-Of-Dt
                               @DATE    :         :02:P.
               05  O6557082-Ann-Ded-At
                               @AMOUNT-L :AMOUNT-L  :01:4.
               05  O6557082-Ann-Ded-Dspl-Cd-Tx
                               @TEXT      :TEXT60    :01:P.
               05  O6557082-Tot-Cpay-At
                               @AMOUNT-L :AMOUNT-L  :01:4.
               05  O6557082-TotCpay-Dspl-Cd-Tx
                               @TEXT      :TEXT60    :01:P.
               05  O6557082-Ee-PrYr-Tot-At
                               @AMOUNT-L :AMOUNT-L  :01:4.
               05  O6557082-Ee-PrYr-Dspl-Cd-Tx
                               @TEXT      :TEXT60    :01:P.
               05  O6557082-Ee-PrYr-Ftnt-1-Cd
                               @TEXT      :TEXT60    :01:P.
               05  O6557082-Er-PrYr-Tot-At
                               @AMOUNT-L :AMOUNT-L  :01:4.
               05  O6557082-Er-PrYr-Dspl-Cd-Tx
                               @TEXT      :TEXT60    :01:P.
               05  O6557082-EeOopPrYrDsplCd-Tx
                               @TEXT      :TEXT60    :01:P.
               05  O6557082-Er-Pd-At
                               @AMOUNT-L :AMOUNT-L  :01:4.
               05  O6557082-Er-Pd-Dspl-Cd-Tx
                               @TEXT      :TEXT60    :01:P.
               05  O6557082-Er-Pd-Ftnt-1-Cd
                               @TEXT      :TEXT60    :01:P.
               05  O6557082-Er-Pd-Ftnt-2-Cd
                               @TEXT      :TEXT60    :01:P.
               05  O6557082-Er-Prem-At
                               @AMOUNT-L :AMOUNT-L  :01:4.
               05  O6557082-Er-Prem-Dspl-Cd-Tx
                               @TEXT      :TEXT60    :01:P.
               05  O6557082-DtlFldAPI-Ar-Ct
                               @COUNTER   :UCOUNT40  :01:P.
               05  O6557082-Filler-3-Ct
                               @OTPTFILLCT:OTPTFILLCT:01:P .
               05  O6557082-DtlFldAPI-Ar
                               OCCURS 0 TO 12 TIMES
                               DEPENDING ON O6557082-DtlFldAPI-Ar-Ct
                               INDEXED BY O6557082-DtlFldAPI-Ar-Indx.
                   07  O6557082-Dtl-Fld-Cd-Tx
                               @TEXT      :TEXT60    :01:P.
                   07  O6557082-Dtl-Fld-At
                               @AMOUNT-L :AMOUNT-L  :01:4.
                   07  O6557082-Dtl-Fld-Dspl-Cd-Tx
                               @TEXT      :TEXT60    :01:P.
                   07  O6557082-Hstr-Dtl-Fld-At
                               @AMOUNT-L :AMOUNT-L  :01:4.
                   07  O6557082-HstrDtlFld-Dspl-Tx
                               @TEXT      :TEXT60    :01:P.
                   07  O6557082-Filler-4-Ct
                               @OTPTFILLCT:OTPTFILLCT:01:P .
           03  O6557082-Filler-8-Ct
                               @OTPTFILLCT:OTPTFILLCT:01:P .

      ------------------------------------------------------------------
      --  END  ---> THIS WILL NOT COMPILE
      ------------------------------------------------------------------
--#HasbroCodeGenEnd 
-@EndIf
       01  LS-API-View-Ar.
               Occurs 0 to 39940 Times                                   
               Depending on WS-API-Ct.
               05  LS-API-Filler
                               @FILLER  :FILLER    :01:P.

       01  LS-API-View-1.
           03  O6557082-Er-Dspl-Cd-Tx
                               @TEXT      :TEXT60    :01:P.
           03  O6557082-Vsn-Dspl-Cd-Tx
                               @TEXT      :TEXT60    :01:P.
           03  O6557082-HCSA-Dspl-Cd-Tx
                               @TEXT      :TEXT60    :01:P.
           03  O6557082-Hstr-Dspl-Cd-Tx
                               @TEXT      :TEXT60    :01:P.
           03  O6557082-HCCSPlanDataAr-Ct
                               @COUNTER   :UCOUNT40  :01:P.

           03  O6557082-Skip-Ct                                          --67712
                              @COUNTER   :UCOUNT40  :01:P.               --67712
           03  O6557082-CstmText-Ar-Ct                                   --67712
                              @COUNTER   :UCOUNT40  :01:P.               --67712
                                                                         --67712
       01  CstmTextAPI-Ar.                                               --67712
           03 O6557082-CstmTextAPI-Ar                                    --67712
              Occurs 10 Times.                                           --67712
              05 CstmTextFiller                                          --67712
                               @FILLER  :FILLER    :01:P.                --67712
                                                                         --67712
       01  LS-API-View-1a.                                               --67712
      --     03  O6557082-CstmText-Ar.                                   --67712
      --                    OCCURS 0 TO 10 TIMES                         --67712
      --                    DEPENDING ON O6557082-CstmText-Ar-Ct         --67712
      --                    INDEXED BY O6557082-CstmTextAPI-Ar-Indx.     --67712
                                                                         --67712
               05  O6557082-Cstm-Text-Id                                 --67712
                               @INTERNALID:INTERNALID:01:P.              --67712
               05  O6557082-Cstm-Vl-Tx                                   --67712
                               @TEXT      :TEXT30    :01:P.              --67712
               05  O6557082-Filler-5-Ct                                  --67712
                               @OTPTFILLCT:OTPTFILLCT:01:P.              --67712
                                                                         --67712
       01  LS-API-View-1b.                                               --67712
           03  O6557082-Filler-2-Ct
                               @OTPTFILLCT:OTPTFILLCT:01:P .

       01  HCCSPlanDataAPI-Ar.
           03 O6557082-HCCSPlanDataAPI-Ar
              Occurs 10 Times.
              05 HCCSPlanDataAPIFiller
                               @FILLER  :FILLER    :01:P.

       01  LS-API-View-2.
      --     03  O6557082-HCCSPlanDataAPI-Ar.
      --                    OCCURS 0 TO 10 TIMES
      --                    DEPENDING ON O6557082-HCCSPlanDataAr-Ct
      --                    INDEXED BY O6557082-HCCSPlanDataAPI-Ar-Indx.
               05  O6557082-Plan-Id
                               @SETID   :SETIDU   :01:P.
               05  O6557082-No-Cv-Opt-Cd
                               @YNCODE  :         :01:P.
               05  O6557082-HcCvBnftTypeCd-Tx
                               @TEXT      :TEXT60    :01:P.
               05  O6557082-Carr-Cd
                               @CODE    :CODE6    :01:P.
               05  O6557082-Carr-Prcs-Nm
                               @TEXT    :TEXT50    :01:P.
               05  O6557082-Prfd-Vndr-Cd
                               @YNCODE  :         :01:P.
               05  O6557082-Plan-SSO-Vl-Tx
                               @TEXT    :TEXT60    :01:P.
               05  O6557082-Plan-Web-URL-Tx
                               @TEXT    :TEXT200    :01:P.
               05  O6557082-Plan-Ftnt-1-Cd
                               @TEXT      :TEXT60    :01:P.
               05  O6557082-Your-Plan-Pr-At
                               @AMOUNT-L :AMOUNT-L  :01:4.
               05  O6557082-Plan-Pr-Dspl-Cd-Tx
                               @TEXT      :TEXT60    :01:P.
               05  O6557082-Your-Pr-Ftnt-1-Cd
                               @TEXT      :TEXT60    :01:P.
               05  O6557082-OOP-Dspl-Cd-Tx
                               @TEXT      :TEXT60    :01:P.
               05  O6557082-OOP-Ftnt-1-Cd
                               @TEXT      :TEXT60    :01:P.
               05  O6557082-As-Of-Dt
                               @DATE    :         :02:P.
               05  O6557082-Ann-Ded-At
                               @AMOUNT-L :AMOUNT-L  :01:4.
               05  O6557082-Ann-Ded-Dspl-Cd-Tx
                               @TEXT      :TEXT60    :01:P.
               05  O6557082-Tot-Cpay-At
                               @AMOUNT-L :AMOUNT-L  :01:4.
               05  O6557082-TotCpay-Dspl-Cd-Tx
                               @TEXT      :TEXT60    :01:P.
               05  O6557082-Ee-PrYr-Tot-At
                               @AMOUNT-L :AMOUNT-L  :01:4.
               05  O6557082-Ee-PrYr-Dspl-Cd-Tx
                               @TEXT      :TEXT60    :01:P.
               05  O6557082-Ee-PrYr-Ftnt-1-Cd
                               @TEXT      :TEXT60    :01:P.
               05  O6557082-Er-PrYr-Tot-At
                               @AMOUNT-L :AMOUNT-L  :01:4.
               05  O6557082-Er-PrYr-Dspl-Cd-Tx
                               @TEXT      :TEXT60    :01:P.
               05  O6557082-EeOopPrYrDsplCd-Tx
                               @TEXT      :TEXT60    :01:P.
               05  O6557082-Er-Pd-At
                               @AMOUNT-L :AMOUNT-L  :01:4.
               05  O6557082-Er-Pd-Dspl-Cd-Tx
                               @TEXT      :TEXT60    :01:P.
               05  O6557082-Er-Pd-Ftnt-1-Cd
                               @TEXT      :TEXT60    :01:P.
               05  O6557082-Er-Pd-Ftnt-2-Cd
                               @TEXT      :TEXT60    :01:P.
               05  O6557082-Er-Prem-At
                               @AMOUNT-L :AMOUNT-L  :01:4.
               05  O6557082-Er-Prem-Dspl-Cd-Tx
                               @TEXT      :TEXT60    :01:P.
               05  O6557082-DtlFldAPI-Ar-Ct
                               @COUNTER   :UCOUNT40  :01:P.
               05  O6557082-Filler-3-Ct
                               @OTPTFILLCT:OTPTFILLCT:01:P .

       01  DtlFldAPI-Ar.
           03 O6557082-DtlFldAPI-Ar
              Occurs 12 Times.
              05 DtlFldAPIFiller
                               @FILLER  :FILLER    :01:P.

       01  LS-API-View-3.
      --       05  O6557082-DtlFldAPI-Ar.
      --                       OCCURS 0 TO 100 TIMES
      --                       DEPENDING ON O6557082-DtlFldAPI-Ar-Ct
      --                       INDEXED BY O6557082-DtlFldAPI-Ar-Indx.
                   07  O6557082-Dtl-Fld-Cd-Tx
                               @TEXT      :TEXT60    :01:P.
                   07  O6557082-Dtl-Fld-At
                               @AMOUNT-L :AMOUNT-L  :01:4.
                   07  O6557082-Dtl-Fld-Dspl-Cd-Tx
                               @TEXT      :TEXT60    :01:P.
                   07  O6557082-Hstr-Dtl-Fld-At
                               @AMOUNT-L :AMOUNT-L  :01:4.
                   07  O6557082-HstrDtlFld-Dspl-Tx
                               @TEXT      :TEXT60    :01:P.
                   07  O6557082-Filler-4-Ct
                               @OTPTFILLCT:OTPTFILLCT:01:P .

       01  LS-API-View-4.
       03  O6557082-Filler-8-Ct
                           @OTPTFILLCT:OTPTFILLCT:01:P .