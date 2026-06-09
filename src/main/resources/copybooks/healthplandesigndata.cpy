      *
      ******************************************************************
      *    Name - PlanDesignData Copybook.
      *
      *    Description - HMPDDS copy book.
      *
      *    Basit Log
      *
      *    Date      Issue           Description/Feature        Author
      *  --------   -------  -------------------------------------------
      * 28/01/2026  ASP92926  Add Plan design data Structure
      ******************************************************************
      *
      ------------------------------------------------------------------
      --  META TAGS
      *@@META GLOBAL                : EXTENDS : None.
      *@@META GLOBAL                : SERVICE : HM.
      *@@META OSAVVI-APIStructure   : EXCLUDE : EXCLUDE.
      *@@META LS-SAVVI-View-1       : EXCLUDE : EXCLUDE.
      *@@META LS-SAVVI-Plan-Ar      : EXCLUDE : EXCLUDE.
      *@@META LS-SAVVI-View-2       : EXCLUDE : EXCLUDE.
      *@@META LS-SAVVI-Opt-Ar       : EXCLUDE : EXCLUDE.
      *@@META LS-SAVVI-View-3       : EXCLUDE : EXCLUDE.
      *@@META LS-SAVVI-Ntwr-Ar      : EXCLUDE : EXCLUDE.
      *@@META LS-SAVVI-View-4       : EXCLUDE : EXCLUDE.
      *@@META LS-Mdcl-Sv-Ar         : EXCLUDE : EXCLUDE.
      *@@META LS-SAVVI-View-5       : EXCLUDE : EXCLUDE.
      *@@META LS-SAVVI-View-6       : EXCLUDE : EXCLUDE.
      *@@META LS-SAVVI-View-11      : EXCLUDE : EXCLUDE.
      *@@META LS-SAVVI-View-12      : EXCLUDE : EXCLUDE.
      *@@META LS-SAVVI-View-13      : EXCLUDE : EXCLUDE.
      *@@MATCHLENGTH OSAVVI-APIStructure : PlanDesignData.
      ------------------------------------------------------------------

-@IfDef GenXML
--#HasbroCodeGenStart
--#JavaProperty    subServiceName=SAVVIPLANDESIGNDATA subServiceVersion=1 
--#JavaProperty    domain=healthPlanDesignDataGET 
--#JavaProperty    tbaProject=healthguidance-tba-service
--#JavaProperty    foc=7419 focVersion=2 helperVersion=0
--#JavaProperty    marshallerVersion=v2

--#Set Request
      ------------------------------------------------------------------
      --  Input Structure.
      ------------------------------------------------------------------

 	   01 PlanDesignDataRequest.
          03 FILLER-1-Ct
                               @OTPTFILLCT:OTPTFILLCT:01:P.

      ------------------------------------------------------------------
      --  Output Structure.
      ------------------------------------------------------------------
--#Set Response
      ------------------------------------------------------------------
      --   Combined Structure for medical, dental & vision data
      ------------------------------------------------------------------
       01 PlanDesignData.
          03 SV2U-Plan-Ar-Ct
                               @COUNTER   :UCOUNT40  :01:P.
          03 SV2U-Filler-1-Ct
                               @OTPTFILLCT:OTPTFILLCT:01:P.
          03 SV2U-Plan-Ar
             Occurs 0 to 10 Times
             Depending On SV2U-Plan-Ar-Ct.
             05 SV2U-Plan-Id-Tx
                               @CODE      :CODE14    :01:P.
             05 SV2U-Prdc-Type-Tx
                               @TEXT      :TEXT60    :01:P.
             05 SV2U-EfBegDt
                               @DATE      :          :02:P.
             05 SV2U-EfEndDt
                               @DATE      :          :02:P.
             05 SV2U-Opt-Ar-Ct
                               @COUNTER   :UCOUNT40  :01:P.
             05 SV2U-Filler-2-Ct
                               @OTPTFILLCT:OTPTFILLCT:01:P.
             05 SV2U-Opt-Ar
                OCCURS 0 TO 50 TIMES
                Depending on SV2U-Opt-Ar-Ct.
                07 SV2U-Opt-Id
                               @TEXT      :TEXT9     :01:P.
                07 SV2U-Opt-Type-Tx
                               @TEXT      :TEXT60    :01:P.
                07 SV2U-Cv-Id
                               @TEXT      :TEXT9     :01:P.
                07 SV2U-Cmps-Plds-Id
                               @TEXT      :TEXT9     :01:P.
                07 SV2U-HC-Carr-Prcs-ID
                               @TEXT      :TEXT9     :01:P.
                07 SV2U-Ntwr-Ar-Ct
                               @COUNTER   :UCOUNT40  :01:P.
                07 SV2U-Filler-3-Ct
                               @OTPTFILLCT:OTPTFILLCT:01:P.
      ------------------------------------------------------------------
      --                 Network Array
      ------------------------------------------------------------------
                07 SV2U-Ntwr-Ar
                   Occurs 0 To 2 Times
                   Depending on SV2U-Ntwr-Ar-Ct.
                   09 SV2U-Ntwr-Type-Tx
                               @STRING    :STRING15  :01:P.
                   09 SV2U-AddlData-Id
                               @SETID     :SETIDU    :01:P.
                   09 SV2U-AddlData-Titl-Tx
                               @STRING    :STRING60  :01:P.
                   09 SV2U-Has-Pvcr-Cd
                               @CODE      :CODE1     :01:P.
                   09 SV2U-Is-Copay-Ded
                               @CODE      :CODE1     :01:P.
                   09 SV2U-Only-Cv-Enum-Sv
                               @CODE      :CODE1     :01:P.
                   09 SV2U-Cins-Pt
                               @STRING    :STRING30  :01:P.
                   09 SV2U-CoPay-At
                               @STRING    :STRING30  :01:P.
                   09 SV2U-Indv-Ann-Ded-At
                               @STRING    :STRING30  :01:P.
                   09 SV2U-Sngl-Ann-Ded-At
                               @STRING    :STRING30  :01:P.
                   09 SV2U-Fmly-Ann-Ded-At
                               @STRING    :STRING30  :01:P.
                   09 SV2U-Indv-Oop-Max-At
                               @STRING    :STRING30  :01:P.
                   09 SV2U-Sngl-Oop-Max-At
                               @STRING    :STRING30  :01:P.
                   09 SV2U-Fmly-Oop-Max-At
                               @STRING    :STRING30  :01:P.
                   09 SV2U-Indv-Ann-Lmt-At
                               @STRING    :STRING30  :01:P.
                   09 SV2U-Fmly-Ann-Lmt-At
                               @STRING    :STRING30  :01:P.
                   09 SV2U-Subs-Wlns-Bnft-At
                               @STRING    :STRING30  :01:P.
                   09 SV2U-Chld-Wlns-Bnft-At
                               @STRING    :STRING30  :01:P.
                   09 SV2U-Sps-Wlns-Bnft-At
                               @STRING    :STRING30  :01:P.
                   09 SV2U-Wlns-Bnft-Lmt-At
                               @STRING    :STRING30  :01:P.
                   09 SV2U-Has-Prvnt-Cr
                               @YNCODE    :          :01:P.
                   09 SV2U-Is-Copay-Deduct
                               @YNCODE    :          :01:P.
                   09 SV2U-Cv-Enum-Srv
                               @YNCODE    :          :01:P.
                   09 SV2U-Pay-Out-Strt-On
                               @AMOUNT-L:AMOUNT-L    :01:4.
                   09 SV2U-Sv-Ar-Ct
                               @COUNTER   :UCOUNT40  :01:P.
                   09 SV2U-Filler-4-Ct
                               @OTPTFILLCT:OTPTFILLCT:01:P.
      ------------------------------------------------------------------
      --                 Service Array
      ------------------------------------------------------------------
                   09 SV2U-Sv-Ar
                      Occurs 0 To 25 Times
                      Depending on SV2U-Sv-Ar-Ct.
                      11 SV2U-Sv-Type-Tx
                               @STRING    :STRING30  :01:P.
                      11 SV2U-Data-Id
                               @TEXT      :TEXT9     :01:P.
                      11 SV2U-Data-Elm-Tx
                               @STRING    :VAR200    :01:P.
                      11 SV2U-Sv-Atrb-Ar-Ct
                               @COUNTER   :UCOUNT40  :01:P.
                      11 SV2U-Filler-5-Ct
                               @OTPTFILLCT:OTPTFILLCT:01:P.
                      11 SV2U-Sv-Atrb-Ar
                         Occurs 0 To 100 Times
                         Depending on SV2U-Sv-Atrb-Ar-Ct.
                         13 SV2U-Sv-Atrb-Nm
                               @STRING    :STRING30  :01:P.
                         13 SV2U-Sv-Atrb-Vl
                               @STRING    :STRING30  :01:P.
                         13 SV2U-Sv-Atrb-Fld-Type
                               @TEXT      :TEXT60    :01:P.
                         13 SV2U-Filler-6-Ct
                               @OTPTFILLCT:OTPTFILLCT:01:P.
                      11 SV2U-Filler-7-Ct
                               @OTPTFILLCT:OTPTFILLCT:01:P.
                   09 SV2U-Filler-8-Ct
                               @OTPTFILLCT:OTPTFILLCT:01:P.
                07 SV2U-Filler-9-Ct
                               @OTPTFILLCT:OTPTFILLCT:01:P.
             05 SV2U-Filler-10-Ct
                               @OTPTFILLCT:OTPTFILLCT:01:P.
          03 SV2U-Filler-11-Ct
                               @OTPTFILLCT:OTPTFILLCT:01:P.

--#HasbroCodeGenEnd
-@EndIf

      ------------------------------------------------------------------
      --  "Flattening" out of the nested variable stuff above...
      ------------------------------------------------------------------
       01 OSAVVI-APIStructure.
          03 SAVVI-Dummy-Ar
             OCCURS 316865072 TIMES.
             05 SAVVI-Filler
                               @FILLER    :FILLER    :01:P.

       01 LS-SAVVI-View-1.
          03 SV2U-Plan-Ar-Ct
                               @COUNTER   :UCOUNT40  :01:P.
          03 SV2U-Filler-1-Ct
                               @OTPTFILLCT:OTPTFILLCT:01:P.

       01 LS-SAVVI-Plan-Ar.
          03 SV2U-Plan-Ar
             Occurs 10 Times.
             05 SAVVI-Plan-Ar-Filler
                               @FILLER  :FILLER    :01:P.

       01 LS-SAVVI-View-2.
             05 SV2U-Plan-Id-Tx
                               @CODE      :CODE14    :01:P.
             05 SV2U-Prdc-Type-Tx
                               @TEXT      :TEXT60    :01:P.
             05 SV2U-EfBegDt
                               @DATE      :          :02:P.
             05 SV2U-EfEndDt
                               @DATE      :          :02:P.
             05 SV2U-Opt-Ar-Ct
                               @COUNTER   :UCOUNT40  :01:P.
             05 SV2U-Filler-2-Ct
                               @OTPTFILLCT:OTPTFILLCT:01:P.

       01 LS-SAVVI-Opt-Ar.
             05 SV2U-Opt-Ar
                Occurs 50 Times.
                07 SAVVI-Opt-Ar-Filler
                               @FILLER  :FILLER    :01:P.

       01 LS-SAVVI-View-3.
                07 SV2U-Opt-Id
                               @TEXT      :TEXT9     :01:P.
                07 SV2U-Opt-Type-Tx
                               @TEXT      :TEXT60    :01:P.
                07 SV2U-Cv-Id
                               @TEXT      :TEXT9     :01:P.
                07 SV2U-Cmps-Plds-Id
                               @TEXT      :TEXT9     :01:P.
                07 SV2U-HC-Carr-Prcs-ID
                               @TEXT      :TEXT9     :01:P.
                07 SV2U-Ntwr-Ar-Ct
                               @COUNTER   :UCOUNT40  :01:P.
                07 SV2U-Filler-3-Ct
                               @OTPTFILLCT:OTPTFILLCT:01:P.

       01 LS-SAVVI-Ntwr-Ar.
                07 SV2U-Ntwr-Ar
                   Occurs 2 Times.
                   09 SAVVI-Ntwr-Ar-Filler
                               @FILLER  :FILLER    :01:P.

       01 LS-SAVVI-View-4.
                   09 SV2U-Ntwr-Type-Tx
                               @STRING    :STRING15  :01:P.
                   09 SV2U-AddlData-Id
                               @SETID     :SETIDU    :01:P.
                   09 SV2U-AddlData-Titl-Tx
                               @STRING    :STRING60  :01:P.
                   09 SV2U-Has-Pvcr-Cd
                               @CODE      :CODE1     :01:P.
                   09 SV2U-Is-Copay-Ded
                               @CODE      :CODE1     :01:P.
                   09 SV2U-Only-Cv-Enum-Sv
                               @CODE      :CODE1     :01:P.
                   09 SV2U-Cins-Pt
                               @STRING    :STRING30  :01:P.
                   09 SV2U-CoPay-At
                               @STRING    :STRING30  :01:P.
                   09 SV2U-Indv-Ann-Ded-At
                               @STRING    :STRING30  :01:P.
                   09 SV2U-Sngl-Ann-Ded-At
                               @STRING    :STRING30  :01:P.
                   09 SV2U-Fmly-Ann-Ded-At
                               @STRING    :STRING30  :01:P.
                   09 SV2U-Indv-Oop-Max-At
                               @STRING    :STRING30  :01:P.
                   09 SV2U-Sngl-Oop-Max-At
                               @STRING    :STRING30  :01:P.
                   09 SV2U-Fmly-Oop-Max-At
                               @STRING    :STRING30  :01:P.
                   09 SV2U-Indv-Ann-Lmt-At
                               @STRING    :STRING30  :01:P.
                   09 SV2U-Fmly-Ann-Lmt-At
                               @STRING    :STRING30  :01:P.
                   09 SV2U-Subs-Wlns-Bnft-At
                               @STRING    :STRING30  :01:P.
                   09 SV2U-Chld-Wlns-Bnft-At
                               @STRING    :STRING30  :01:P.
                   09 SV2U-Sps-Wlns-Bnft-At
                               @STRING    :STRING30  :01:P.
                   09 SV2U-Wlns-Bnft-Lmt-At
                               @STRING    :STRING30  :01:P.
                   09 SV2U-Has-Prvnt-Cr
                               @YNCODE    :          :01:P.
                   09 SV2U-Is-Copay-Deduct
                               @YNCODE    :          :01:P.
                   09 SV2U-Cv-Enum-Srv
                               @YNCODE    :          :01:P.
                   09 SV2U-Pay-Out-Strt-On
                               @AMOUNT-L:AMOUNT-L    :01:4.
                   09 SV2U-Sv-Ar-Ct
                               @COUNTER   :UCOUNT40  :01:P.
                   09 SV2U-Filler-4-Ct
                               @OTPTFILLCT:OTPTFILLCT:01:P.

       01 LS-Sv-Ar.
                   09 SV2U-Sv-Ar
                      Occurs 25 Times.
                      11 SAVVI-Sv-Ar-Filler
                               @FILLER    :FILLER    :01:P.

       01 LS-SAVVI-View-5.
                      11 SV2U-Sv-Type-Tx
                               @STRING    :STRING30  :01:P.
                      11 SV2U-Data-Id
                               @TEXT      :TEXT9     :01:P.
                      11 SV2U-Data-Elm-Tx
                               @STRING    :VAR200    :01:P.
                      11 SV2U-Sv-Atrb-Ar-Ct
                               @COUNTER   :UCOUNT40  :01:P.
                      11 SV2U-Filler-5-Ct
                               @OTPTFILLCT:OTPTFILLCT:01:P.

       01 LS-Sv-Atrb-Ar.
                      11 SV2U-Sv-Atrb-Ar
                         Occurs 100 Times.
                         13 SAVVI-Sv-Atrb-Ar-Filler
                               @FILLER    :FILLER    :01:P.

       01 LS-SAVVI-View-6.
                         13 SV2U-Sv-Atrb-Nm
                               @STRING    :STRING30  :01:P.
                         13 SV2U-Sv-Atrb-Vl
                               @STRING    :STRING30  :01:P.
                         13 SV2U-Sv-Atrb-Fld-Type
                               @TEXT      :TEXT60    :01:P.
                         13 SV2U-Filler-6-Ct
                               @OTPTFILLCT:OTPTFILLCT:01:P.

       01 LS-SAVVI-View-7.
                      11 SV2U-Filler-7-Ct
                               @OTPTFILLCT:OTPTFILLCT:01:P.

       01 LS-SAVVI-View-8.
                   09 SV2U-Filler-8-Ct
                               @OTPTFILLCT:OTPTFILLCT:01:P.

       01 LS-SAVVI-View-9.
                07 SV2U-Filler-9-Ct
                               @OTPTFILLCT:OTPTFILLCT:01:P.

       01 LS-SAVVI-View-10.
             05 SV2U-Filler-10-Ct
                               @OTPTFILLCT:OTPTFILLCT:01:P.

       01 LS-SAVVI-View-11.
          03 SV2U-Filler-11-Ct
                               @OTPTFILLCT:OTPTFILLCT:01:P.


