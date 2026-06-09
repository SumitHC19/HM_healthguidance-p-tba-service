      *
      ******************************************************************
      *    Name - C7615Pst.cpy
      *
      *    Description - This copybook contains MEE data. It is
      *                  designed to support API.
      *
      *    Basit Log
      *
      *    Date      Issue           Description/Feature
      *  --------   -------  -------------------------------------------
      * 02/12/2019  KD97786  Created documentation section.
      ******************************************************************
      *
      *****************************************************************2
      * COPYBOOK GENERATED ON 2019-02-12
      * FOR: PostBnftGdncQuesAndAns on PORTAL for API PLATFORM
      *****************************************************************2
      
      
      
      -@IfDef GenXML

--#HasbroCodeGenStart
--#JavaProperty    subServiceName=UPDTBNFTGDNCANSAPI subServiceVersion=1 
--#JavaProperty    domain=personanswersPOST 
--#JavaProperty    tbaProject=healthguidance-tba-service
--#JavaProperty    foc=7419 focVersion=2 helperVersion=0
--#JavaProperty    marshallerVersion=v2

--#Set Request


      ------------------------------------------------------------------
      --   CM02 API Structure.
      ------------------------------------------------------------------
       01  CM02-API-Structure.
            03 CM02-API-Act-Ref-Nmbr-Id
                                         @REFNUM    :REFNUMU   :01:P.
            03 CM02-API-Plan-Id
                                         @SETID     :SETIDU    :01:P.
            03 CM02-API-Cplt-Dt
                                         @DATE      :          :02:P.
            03 CM02-API-MEE-Gdnc-Cd
                                         @STRING    :STRING30  :01:P.                           
            03 CM02-API-DpndSvUtilAr-Ct
                                         @COUNTER   :UCOUNT40  :01:P.
            03 CM02-API-DpndSvUtilAr
                           Occurs 0 To 588 times
                           Depending on CM02-API-DpndSvUtilAr-Ct.
               05 CM02-API-Cv-Prsn-Intn-Id
                                         @SYSID     :          :01:P.
               05 CM02-API-Cm-Sv-Id
                                         @SETID     :SETIDU    :01:P.
               05 CM02-API-Sv-Qy
                                         @QUANTITY  :QUANTITY4 :01:P.
               05 CM02-API-MEE-Estm-Cd
                                         @STRING    :STRING30  :01:P.
               05 CM02-API-Filler-1-Cd
                                         @YNCODE    :          :01:P.
           03  CM02-API-Filler-2-Cd
                                         @YNCODE    :          :01:P.


--#HasbroCodeGenEnd
-@EndIf
