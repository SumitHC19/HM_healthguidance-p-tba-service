      *
      ******************************************************************
      *    Name - C7615Ap1.cpy
      *
      *    Description - This copybook contains MEE data. It is
      *                  designed to support BenGuidenceAPI.
      *
      *    Basit Log
      *
      *    Date      Issue           Description/Feature
      *  --------   -------  -------------------------------------------
      * 03/05/2019  KD97786  Created documentation section.
      ******************************************************************
      --  META TAGS
      *@@META GLOBAL : EXTENDS : None.
      *@@META GLOBAL : SERVICE : HM.
      *@@META LS-API04-View-Ar : EXCLUDE : EXCLUDE.
      *@@META LS-API04-View-1  : EXCLUDE : EXCLUDE.
      *@@META API04-Opt-Ar     : EXCLUDE : EXCLUDE.
      *@@META LS-API04-View-2  : EXCLUDE : EXCLUDE.
      *@@META LS-API04-View-3  : EXCLUDE : EXCLUDE.
      *@@MATCHLENGTH O7615084-APIStructure : O7615084-Structure.
      *****************************************************************2
      * COPYBOOK GENERATED ON 2019-03-06
      * FOR: COMPUTEHEALTHCARECOSTSAPI on PORTAL for API PLATFORM
      *****************************************************************2
-@IfDef GenXML

--#HasbroCodeGenStart
--#JavaProperty    subServiceName=COMPUTEHEALTHCARECOSTSAPI subServiceVersion=1 
--#JavaProperty    domain=healthcareCostsGET 
--#JavaProperty    tbaProject=healthguidance-tba-service
--#JavaProperty    foc=7419 focVersion=2 helperVersion=0
--#JavaProperty    marshallerVersion=v2

--#Set Request
      
      ------------------------------------------------------------------
      --  Input Structure.
      ------------------------------------------------------------------
       01  I7615084-Structure.

            03 IAPI04-Plan-Id
                                         @SETID     :SETIDU    :01:P.
      --++++++++++++++++Begin Code to Add++++++++++++++++++++++++++++++  --01258
            03 IAPI04-MEE-Gdnc-Cd                                        --01258
                                         @STRING    :STRING30  :01:P.    --01258
      --++++++++++++++++End Code to Add++++++++++++++++++++++++++++++++  --01258
            03 IAPI04-Filler-Cd
                                         @YNFILLCD  :          :01:P.

      ------------------------------------------------------------------
      --  Output Structure.
      ------------------------------------------------------------------
--#Set Response
      ------------------------------------------------------------------
      --  MEE estimates output
      ------------------------------------------------------------------
       01  O7615084-Structure.

            03 OAPI04-Zip-Cd
                                         @ZIPCODE   :          :01:P.
            03 OAPI04-Plan-id
                                         @SETID     :SETIDU    :01:P.
            03 OAPI04-Ques-Cplt-Dt
                                         @DATE      :          :02:P.
            03 OAPI04-MEE-Estm-Cd
                                         @TEXT      :TEXT60    :01:P.
            03 OAPI04-Plan-YY-BegDt
                                         @STRING   :STRING10   :01:P.
            03 OAPI04-Opt-Ar-Ct
                                         @COUNTER   :UCOUNT40  :01:P.
            03 OAPI04-Filler-1-Ct
                                         @OTPTFILLCT:OTPTFILLCT:01:P.
            03 OAPI04-Opt-Ar
                        Occurs 0 To 50 Times
                        Depending on OAPI04-Opt-Ar-Ct.
                05  OAPI04-Opt-Id
                                 @SETID    :SETIDU     :01:P.
                05  OAPI04-Cv-Cat-Id
                                 @SETID    :SETIDU     :01:P.
                05  OAPI04-Tot-Pr-At
                                 @AMOUNT-L :AMOUNT-L   :01:4.
                05  OAPI04-Tot-Cr-At
                                 @AMOUNT-L :AMOUNT-L   :01:4.
                05  OAPI04-Ppt-Sa-Avlb-bal-At
                                 @AMOUNT-L :AMOUNT-L   :01:4.
                05  OAPI04-Ded-At
                                 @AMOUNT-L :AMOUNT-L   :01:4.
                05  OAPI04-Cpay-Ofc-At
                                 @AMOUNT-L :AMOUNT-L   :01:4.
                05  OAPI04-Cpay-Rx-At
                                 @AMOUNT-L :AMOUNT-L   :01:4.
                05  OAPI04-Cpay-Ec-At
                                 @AMOUNT-L :AMOUNT-L   :01:4.
                05  OAPI04-Mdcl-Usg-At
                                 @AMOUNT-L :AMOUNT-L   :01:4.
                05  OAPI04-Rx-Usg-At
                                 @AMOUNT-L :AMOUNT-L   :01:4.
                05  OAPI04-Othr-Expn-At
                                 @AMOUNT-L :AMOUNT-L   :01:4.
                05  OAPI04-Tot-EE-Cost-At
                                 @AMOUNT-L :AMOUNT-L   :01:4.
                05  OAPI04-OOP-Stbl-At
                                 @AMOUNT-L :AMOUNT-L   :01:4.
                05  OAPI04-Net-Pr-At
                                 @AMOUNT-L :AMOUNT-L   :01:4.
                05  OAPI04-Filler-2-Ct
                                 @OTPTFILLCT:OTPTFILLCT:01:P.
            03  OAPI04-Filler-3-Ct
                                 @OTPTFILLCT:OTPTFILLCT:01:P.
                                 
--#HasbroCodeGenEnd
-@EndIf
      ------------------------------------------------------------------
      --   Begin: Linkage Section Views for Output structure.
      ------------------------------------------------------------------
      ------------------------------------------------------------------
      --  Main LS View.
      ------------------------------------------------------------------
        01  O7615084-APIStructure.
            03  LS-Dummy-082-Ar
                Occurs 0 to 9607 Times
                Depending on WS-Ct.
                05  LS-API04-Filler
                               @FILLER  :FILLER    :01:P.

      ------------------------------------------------------------------
      --  LS-API04-View-1.
      ------------------------------------------------------------------
        01 LS-API04-View-1.

            03 OAPI04-Zip-Cd
                                         @ZIPCODE   :          :01:P.
            03 OAPI04-Plan-id
                                         @SETID     :SETIDU    :01:P.
            03 OAPI04-Ques-Cplt-Dt
                                         @DATE      :          :02:P.
            03 OAPI04-MEE-Estm-Cd
                                         @TEXT      :TEXT60    :01:P.
            03 OAPI04-Plan-YY-BegDt
                                         @STRING   :STRING10   :01:P.
            03 OAPI04-Opt-Ar-Ct
                                         @COUNTER   :UCOUNT40  :01:P.
            03 OAPI04-Filler-1-Ct
                                         @OTPTFILLCT:OTPTFILLCT:01:P.

        01 LS-API04-Opt-Ar.
            03 OAPI04-Opt-Ar
                          Occurs 50 Times.
                05  Filler
                                 @CODE      :CODE1     :01:P.

      ------------------------------------------------------------------
      --  LS-API04-View-2.
      ------------------------------------------------------------------
        01 LS-API04-View-2.

                05  OAPI04-Opt-Id
                                 @SETID    :SETIDU     :01:P.
                05  OAPI04-Cv-Cat-Id
                                 @SETID    :SETIDU     :01:P.
                05  OAPI04-Tot-Pr-At
                                 @AMOUNT-L :AMOUNT-L   :01:4.
                05  OAPI04-Tot-Cr-At
                                 @AMOUNT-L :AMOUNT-L   :01:4.
                05  OAPI04-Ppt-Sa-Avlb-bal-At
                                 @AMOUNT-L :AMOUNT-L   :01:4.
                05  OAPI04-Ded-At
                                 @AMOUNT-L :AMOUNT-L   :01:4.
                05  OAPI04-Cpay-Ofc-At
                                 @AMOUNT-L :AMOUNT-L   :01:4.
                05  OAPI04-Cpay-Rx-At
                                 @AMOUNT-L :AMOUNT-L   :01:4.
                05  OAPI04-Mdcl-Usg-At
                                 @AMOUNT-L :AMOUNT-L   :01:4.
                05  OAPI04-Cpay-Ec-At
                                 @AMOUNT-L :AMOUNT-L   :01:4.
                05  OAPI04-Rx-Usg-At
                                 @AMOUNT-L :AMOUNT-L   :01:4.
                05  OAPI04-Othr-Expn-At
                                 @AMOUNT-L :AMOUNT-L   :01:4.
                05  OAPI04-Tot-EE-Cost-At
                                 @AMOUNT-L :AMOUNT-L   :01:4.
                05  OAPI04-OOP-Stbl-At
                                 @AMOUNT-L :AMOUNT-L   :01:4.
                05  OAPI04-Net-Pr-At
                                 @AMOUNT-L :AMOUNT-L   :01:4.
                05  OAPI04-Filler-2-Ct
                                 @OTPTFILLCT:OTPTFILLCT:01:P.

      ------------------------------------------------------------------
      --  LS-API04-View-3.
      ------------------------------------------------------------------
        01 LS-API04-View-3.
            03  OAPI04-Filler-3-Ct
                                 @OTPTFILLCT:OTPTFILLCT:01:P.